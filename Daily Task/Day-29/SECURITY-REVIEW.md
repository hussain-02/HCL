Review my Spring Security configuration as a senior Java security engineer.

Check the following:

1. Are authentication and authorization implemented correctly?
2. Are passwords stored securely?
3. Are BCrypt and PasswordEncoder configured correctly?
4. Are the roles and authorities mapped correctly?
5. Are all sensitive endpoints protected?
6. Is the application unnecessarily permitting any endpoint?
7. Is CSRF disabled for a valid reason?
8. Is HTTP Basic appropriate for this API?
9. Are stateless session settings configured correctly?
10. Can a passenger access admin endpoints?
11. Can an operator delete buses?
12. Are there any privilege escalation risks?

For every issue:
- Identify the affected code.
- Explain why it is a security risk.
- Provide the corrected implementation.
- Explain the security principle involved.

Do not blindly rewrite the project. Review the existing code first.