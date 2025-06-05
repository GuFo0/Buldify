package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/support/*")
public class SupportController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private SupportTicketDAO supportTicketDAO;

    public SupportController() {
        super();
        supportTicketDAO = new SupportTicketDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();

        if (path == null) {
            path = "/";
        }

        switch (path) {
            case "/contact":
                showContactForm(request, response);
                break;
            case "/faq":
                showFAQ(request, response);
                break;
            case "/tickets":
                showUserTickets(request, response);
                break;
            case "/ticket-details":
                showTicketDetails(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/support/contact");
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();

        if (path == null) {
            path = "/";
        }

        switch (path) {
            case "/submit-ticket":
                submitTicket(request, response);
                break;
            case "/reply-ticket":
                replyToTicket(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/support/contact");
                break;
        }
    }

    private void showContactForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/contact.jsp").forward(request, response);
    }

    private void showFAQ(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/faq.jsp").forward(request, response);
    }

    private void showUserTickets(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        List<SupportTicket> tickets = supportTicketDAO.getTicketsByUserId(user.getId());

        request.setAttribute("tickets", tickets);
        request.getRequestDispatcher("/WEB-INF/views/tickets.jsp").forward(request, response);
    }

    private void showTicketDetails(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }

        String ticketIdParam = request.getParameter("id");
        if (ticketIdParam == null || ticketIdParam.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/support/tickets");
            return;
        }

        try {
            int ticketId = Integer.parseInt(ticketIdParam);
            SupportTicket ticket = supportTicketDAO.getTicketById(ticketId);

            if (ticket == null) {
                response.sendRedirect(request.getContextPath() + "/support/tickets");
                return;
            }

            // Verify the ticket belongs to the current user
            User user = (User) session.getAttribute("user");
            if (ticket.getUserId() != user.getId()) {
                response.sendRedirect(request.getContextPath() + "/support/tickets");
                return;
            }

            request.setAttribute("ticket", ticket);
            request.getRequestDispatcher("/WEB-INF/views/ticket-details.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/support/tickets");
        }
    }

    private void submitTicket(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String subject = request.getParameter("subject");
        String message = request.getParameter("message");

        if (name == null || email == null || subject == null || message == null ||
                name.trim().isEmpty() || email.trim().isEmpty() || subject.trim().isEmpty() || message.trim().isEmpty()) {
            request.setAttribute("errorMessage", "All fields are required");
            request.getRequestDispatcher("/WEB-INF/views/contact.jsp").forward(request, response);
            return;
        }

        // Create ticket
        SupportTicket ticket = new SupportTicket();
        ticket.setName(name);
        ticket.setEmail(email);
        ticket.setSubject(subject);
        ticket.setMessage(message);

        // If user is logged in, link ticket to user
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            User user = (User) session.getAttribute("user");
            ticket.setUserId(user.getId());
        }

        supportTicketDAO.saveTicket(ticket);

        request.setAttribute("successMessage", "Your ticket has been submitted. We will get back to you soon.");
        request.getRequestDispatcher("/WEB-INF/views/contact.jsp").forward(request, response);
    }

    private void replyToTicket(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/user/login");
            return;
        }

        String ticketIdParam = request.getParameter("ticketId");
        String reply = request.getParameter("reply");

        if (ticketIdParam == null || reply == null || ticketIdParam.trim().isEmpty() || reply.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/support/tickets");
            return;
        }

        try {
            int ticketId = Integer.parseInt(ticketIdParam);
            SupportTicket ticket = supportTicketDAO.getTicketById(ticketId);

            if (ticket == null) {
                response.sendRedirect(request.getContextPath() + "/support/tickets");
                return;
            }

            // Verify the ticket belongs to the current user
            User user = (User) session.getAttribute("user");
            if (ticket.getUserId() != user.getId()) {
                response.sendRedirect(request.getContextPath() + "/support/tickets");
                return;
            }

            // Add reply to ticket
            supportTicketDAO.addReplyToTicket(ticketId, reply, user.getId());

            response.sendRedirect(request.getContextPath() + "/support/ticket-details?id=" + ticketId);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/support/tickets");
        }
    }
}
