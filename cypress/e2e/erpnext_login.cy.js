describe("ERPNext Demo - Login Page Verification", () => {
  it("CY01: Verify that the ERPNext login page loads correctly", () => {
    // 1. Open ERPNext login page
    cy.visit("/login");

    // 2. Verify that the page loads with expected URL and title
    cy.url().should("include", "/login");
    cy.title().should("include", "Login");

    // 3. Verify the login heading is visible
    cy.get(".for-login h4")
      .should("be.visible")
      .and("contain.text", "Login");

    // 4. Verify the username/email field is visible and enabled
    cy.get("#login_email")
      .should("be.visible")
      .and("be.enabled");

    // 5. Verify the password field is visible and enabled
    cy.get("#login_password")
      .should("be.visible")
      .and("be.enabled");

    // 6. Verify the login submit button is visible
    cy.get("button.btn-login")
      .should("be.visible")
      .and("be.enabled");
  });
});
