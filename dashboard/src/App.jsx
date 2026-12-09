import React, { useState } from "react";

const NAV_ITEMS = [
  { id: "overview", label: "Overview" },
  { id: "selenium", label: "Selenium Automation" },
  { id: "cypress", label: "Cypress Testing" },
  { id: "jmeter", label: "JMeter Performance" },
  { id: "jenkins", label: "Jenkins CI/CD" },
  { id: "defects", label: "Defect Management" },
  { id: "docs", label: "Test Documentation" },
  { id: "architecture", label: "System Architecture" },
];

const SELENIUM_TESTS = [
  { id: "TC01", desc: "Login page verification", status: "PASS", detail: "Verified login heading, email, password, and submit button" },
  { id: "TC02", desc: "Invalid login verification", status: "PASS", detail: "Verified genuine login rejection on /login" },
  { id: "TC03", desc: "Customer management verification", status: "SKIPPED", detail: "Requires ERPNEXT_EMAIL / ERPNEXT_PASSWORD session" },
  { id: "TC04", desc: "Item management verification", status: "SKIPPED", detail: "Requires ERPNEXT_EMAIL / ERPNEXT_PASSWORD session" },
  { id: "TC05", desc: "Sales Order management verification", status: "SKIPPED", detail: "Requires ERPNEXT_EMAIL / ERPNEXT_PASSWORD session" },
  { id: "TC06", desc: "ERPNext Reports verification", status: "SKIPPED", detail: "Requires ERPNEXT_EMAIL / ERPNEXT_PASSWORD session" },
];

const JMETER_PLANS = [
  { name: "LoadTest_1.jmx", users: 1, rampUp: "1s", xml: "Valid (xmllint)", status: "Configuration validated — load execution pending authorization." },
  { name: "LoadTest_2.jmx", users: 2, rampUp: "2s", xml: "Valid (xmllint)", status: "Configuration validated — load execution pending authorization." },
  { name: "LoadTest_3.jmx", users: 5, rampUp: "5s", xml: "Valid (xmllint)", status: "Configuration validated — load execution pending authorization." },
];

export default function App() {
  const [active, setActive] = useState("overview");
  const [menuOpen, setMenuOpen] = useState(false);

  const currentLabel = NAV_ITEMS.find((n) => n.id === active)?.label || "Overview";

  return (
    <div className="layout">
      <aside className={`sidebar ${menuOpen ? "" : "closed"}`}>
        <div className="brand" style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
          <div>
            <div className="brand-title">ERPNext STQA</div>
            <div className="brand-sub">QA Engineering Platform</div>
          </div>
          <button className="mobile-toggle" onClick={() => setMenuOpen(!menuOpen)}>
            {menuOpen ? "Close" : "Menu"}
          </button>
        </div>

        <nav className="nav-list" aria-label="Primary Navigation">
          {NAV_ITEMS.map((item) => (
            <button
              key={item.id}
              className={`nav-item ${active === item.id ? "active" : ""}`}
              onClick={() => {
                setActive(item.id);
                setMenuOpen(false);
              }}
            >
              <span>{item.label}</span>
            </button>
          ))}
        </nav>
      </aside>

      <div className="main-area">
        <header className="topbar">
          <div className="topbar-left">
            <h1>ERPNext STQA Automation Framework</h1>
            <div className="breadcrumbs">Dashboard / {currentLabel}</div>
          </div>
          <div className="topbar-right">
            <span className="pill pill-verified">Selenium: 2 Passed, 4 Skipped</span>
            <span className="pill pill-verified">Cypress: 1 Passed</span>
            <span className="pill pill-info">Jenkins: Build #6 SUCCESS</span>
          </div>
        </header>

        <main className="content">
          {active === "overview" && (
            <>
              <div className="metrics-grid">
                <div className="metric-card">
                  <div className="metric-label">Selenium Test Cases</div>
                  <div className="metric-value">6</div>
                  <div className="metric-sub">TestNG + POM (Java 21)</div>
                </div>
                <div className="metric-card">
                  <div className="metric-label">Selenium Passed</div>
                  <div className="metric-value">2</div>
                  <div className="metric-sub">TC01, TC02 verified</div>
                </div>
                <div className="metric-card">
                  <div className="metric-label">Selenium Skipped</div>
                  <div className="metric-value">4</div>
                  <div className="metric-sub">Auth credentials required</div>
                </div>
                <div className="metric-card">
                  <div className="metric-label">Cypress Passed</div>
                  <div className="metric-value">1</div>
                  <div className="metric-sub">CY01 (Electron 118)</div>
                </div>
                <div className="metric-card">
                  <div className="metric-label">JMeter Plans Validated</div>
                  <div className="metric-value">3</div>
                  <div className="metric-sub">Execution pending auth</div>
                </div>
                <div className="metric-card">
                  <div className="metric-label">Jenkins Latest Build</div>
                  <div className="metric-value">#6</div>
                  <div className="metric-sub">SUCCESS (2 pass, 4 skip, 3.3s)</div>
                </div>
              </div>

              <div className="panel">
                <h2 className="panel-title">Test Execution Summary (Selenium vs Cypress)</h2>
                <div className="chart-row">
                  <div className="chart-header">
                    <span>Selenium + TestNG (6 Total)</span>
                    <span>2 Passed (33%) · 4 Skipped (67%) · 0 Failed</span>
                  </div>
                  <div className="bar-track">
                    <div className="bar-pass" style={{ width: "33.3%" }} />
                    <div className="bar-skip" style={{ width: "66.7%" }} />
                  </div>
                </div>
                <div className="chart-row" style={{ marginBottom: 0 }}>
                  <div className="chart-header">
                    <span>Cypress E2E (1 Total)</span>
                    <span>1 Passed (100%) · 0 Failed</span>
                  </div>
                  <div className="bar-track">
                    <div className="bar-pass" style={{ width: "100%" }} />
                  </div>
                </div>
              </div>

              <div className="panel">
                <h2 className="panel-title">Component Verification Status</h2>
                <div className="table-wrap">
                  <table>
                    <thead>
                      <tr>
                        <th>Component</th>
                        <th>State</th>
                        <th>Verified Details</th>
                      </tr>
                    </thead>
                    <tbody>
                      <tr>
                        <td><strong>Selenium + TestNG</strong></td>
                        <td><span className="status-badge status-pass">Executed (2 Pass / 4 Skip)</span></td>
                        <td>Java 21 (OpenJDK 21.0.13.1), Maven 3.10.0, BUILD SUCCESS</td>
                      </tr>
                      <tr>
                        <td><strong>Cypress E2E</strong></td>
                        <td><span className="status-badge status-pass">Executed (1 Pass / 0 Fail)</span></td>
                        <td>Cypress 13.17.0 on Electron 118 headless</td>
                      </tr>
                      <tr>
                        <td><strong>Apache JMeter 5.6.3</strong></td>
                        <td><span className="status-badge status-pending">XML Validated / Pending</span></td>
                        <td>3 .jmx plans validated via xmllint; load execution pending</td>
                      </tr>
                      <tr>
                        <td><strong>Jenkins CI (v2.580.3)</strong></td>
                        <td><span className="status-badge status-pass">Build #6 SUCCESS (9 Dec 2026)</span></td>
                        <td>Commit e152f5c, 2 passed, 4 skipped, 3.3s (Historical Build #4 retained)</td>
                      </tr>
                    </tbody>
                  </table>
                </div>
              </div>
            </>
          )}

          {active === "selenium" && (
            <div className="panel">
              <h2 className="panel-title">Selenium WebDriver 4 + TestNG + POM</h2>
              <p style={{ marginBottom: 14, fontSize: 13.5, color: "var(--text-muted)" }}>
                <strong>Environment:</strong> Java 21 · Maven 3.10.0 · <strong>Executed:</strong> 9 Dec 2026 (BUILD SUCCESS) ·{" "}
                <strong>Surefire:</strong> <code>target/surefire-reports/TEST-TestSuite.xml</code> ·{" "}
                <strong>Extent:</strong> <code>test-output/ExtentReport.html</code> ·{" "}
                <strong>Log:</strong> <code>logs/automation.log</code>
              </p>
              <div className="table-wrap">
                <table>
                  <thead>
                    <tr>
                      <th>Test ID</th>
                      <th>Description</th>
                      <th>Status</th>
                      <th>Execution Detail</th>
                    </tr>
                  </thead>
                  <tbody>
                    {SELENIUM_TESTS.map((t) => (
                      <tr key={t.id}>
                        <td><strong>{t.id}</strong></td>
                        <td>{t.desc}</td>
                        <td>
                          <span className={`status-badge ${t.status === "PASS" ? "status-pass" : "status-skip"}`}>
                            {t.status}
                          </span>
                        </td>
                        <td>{t.detail}</td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            </div>
          )}

          {active === "cypress" && (
            <div className="panel">
              <h2 className="panel-title">Cypress E2E Testing</h2>
              <div className="table-wrap">
                <table>
                  <tbody>
                    <tr><th>Cypress Version</th><td>13.17.0</td></tr>
                    <tr><th>Browser</th><td>Electron 118 (headless)</td></tr>
                    <tr><th>Spec File</th><td><code>cypress/e2e/erpnext_login.cy.js</code></td></tr>
                    <tr><th>Test Case</th><td>CY01 — Verify that the ERPNext login page loads correctly</td></tr>
                    <tr><th>Result</th><td><span className="status-badge status-pass">PASSED (1 passed, 0 failed, 0 skipped)</span></td></tr>
                    <tr><th>Video Evidence</th><td><code>cypress/videos/erpnext_login.cy.js.mp4</code></td></tr>
                  </tbody>
                </table>
              </div>
            </div>
          )}

          {active === "jmeter" && (
            <div className="panel">
              <h2 className="panel-title">Apache JMeter 5.6.3 Performance Plans</h2>
              <div className="table-wrap">
                <table>
                  <thead>
                    <tr>
                      <th>Plan Name</th>
                      <th>Virtual Users</th>
                      <th>Ramp-Up</th>
                      <th>XML Validation</th>
                      <th>Execution Status</th>
                    </tr>
                  </thead>
                  <tbody>
                    {JMETER_PLANS.map((p) => (
                      <tr key={p.name}>
                        <td><code>jmeter/{p.name}</code></td>
                        <td>{p.users}</td>
                        <td>{p.rampUp}</td>
                        <td><span className="status-badge status-pass">{p.xml}</span></td>
                        <td><span className="status-badge status-pending">{p.status}</span></td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            </div>
          )}

          {active === "jenkins" && (
            <div className="panel">
              <h2 className="panel-title">Jenkins CI Pipeline (Historical Evidence)</h2>
              <div className="pipeline-flow">
                <span className="pipeline-node">GitHub</span>
                <span className="pipeline-arrow">→</span>
                <span className="pipeline-node">Jenkins (v2.580.3 :8080)</span>
                <span className="pipeline-arrow">→</span>
                <span className="pipeline-node">Maven (Java 21)</span>
                <span className="pipeline-arrow">→</span>
                <span className="pipeline-node">Selenium/TestNG</span>
                <span className="pipeline-arrow">→</span>
                <span className="pipeline-node">JUnit &amp; Artifacts</span>
              </div>
              <div className="table-wrap" style={{ marginTop: 14 }}>
                <table>
                  <tbody>
                    <tr><th>Job Name</th><td><code>ERPNext-STQA-Pipeline</code></td></tr>
                    <tr><th>Latest Build (9 Dec 2026)</th><td>Build #6 — <span className="status-badge status-pass">SUCCESS</span> (commit <code>e152f5c</code>, 3.3s)</td></tr>
                    <tr><th>Historical Evidence</th><td>Build #4 — SUCCESS (retained)</td></tr>
                    <tr><th>Recorded Tests</th><td>6 total: 2 passed, 4 skipped (requires <code>ERPNEXT_EMAIL</code> / <code>ERPNEXT_PASSWORD</code>), 0 failed</td></tr>
                    <tr><th>Archived Artifacts</th><td>JUnit XML, <code>automation.log</code>, <code>ExtentReport.html</code>, 2 screenshots</td></tr>
                  </tbody>
                </table>
              </div>
            </div>
          )}

          {active === "defects" && (
            <div className="panel">
              <h2 className="panel-title">Defect Management</h2>
              <div className="table-wrap">
                <table>
                  <thead>
                    <tr>
                      <th>ID</th>
                      <th>Category</th>
                      <th>Summary</th>
                      <th>Severity / Priority</th>
                      <th>Status</th>
                    </tr>
                  </thead>
                  <tbody>
                    <tr>
                      <td><strong>DEF-01</strong></td>
                      <td>Environment / Availability Issue</td>
                      <td>Original <code>demo.erpnext.com</code> returned HTTP 502 Bad Gateway (not an ERPNext application defect)</td>
                      <td>High / High</td>
                      <td><span className="status-badge status-skip">Workaround: erpnext-demo.frappe.cloud</span></td>
                    </tr>
                  </tbody>
                </table>
              </div>
            </div>
          )}

          {active === "docs" && (
            <div className="panel">
              <h2 className="panel-title">Test Documentation &amp; Deliverables</h2>
              <div className="doc-grid">
                <div className="doc-card">
                  <div>
                    <h4>Test_Cases.xlsx</h4>
                    <p style={{ fontSize: 13, color: "var(--text-muted)" }}>Complete Selenium, Cypress, and JMeter test case specifications.</p>
                  </div>
                  <a className="btn-primary" href="/documentation/Test_Cases.xlsx" download>Download Test_Cases.xlsx</a>
                </div>
                <div className="doc-card">
                  <div>
                    <h4>Defect_Report.xlsx</h4>
                    <p style={{ fontSize: 13, color: "var(--text-muted)" }}>Observed environment availability issue (DEF-01) and evidence.</p>
                  </div>
                  <a className="btn-primary" href="/documentation/Defect_Report.xlsx" download>Download Defect_Report.xlsx</a>
                </div>
                <div className="doc-card">
                  <div>
                    <h4>Traceability_Matrix.xlsx</h4>
                    <p style={{ fontSize: 13, color: "var(--text-muted)" }}>Requirements-to-test-case mapping across all 10 scenarios.</p>
                  </div>
                  <a className="btn-primary" href="/documentation/Traceability_Matrix.xlsx" download>Download Traceability_Matrix.xlsx</a>
                </div>
              </div>
            </div>
          )}

          {active === "architecture" && (
            <div className="panel">
              <h2 className="panel-title">System Architecture</h2>
              <div className="arch-grid">
                <div className="arch-card">
                  <h4>Test Execution</h4>
                  <p>Selenium WebDriver 4 + TestNG + Page Object Model (Java 21, Maven).</p>
                </div>
                <div className="arch-card">
                  <h4>Additional Testing</h4>
                  <p>Cypress 13.17.0 E2E login verification &amp; Apache JMeter 5.6.3 load plans.</p>
                </div>
                <div className="arch-card">
                  <h4>Continuous Integration</h4>
                  <p>GitHub → Jenkins → Maven → Selenium/TestNG → JUnit Reports → Archived Artifacts.</p>
                </div>
                <div className="arch-card">
                  <h4>Dashboard &amp; Documentation</h4>
                  <p>React + Vite QA Dashboard &amp; Excel Test Cases, Defect Report, and RTM.</p>
                </div>
              </div>
            </div>
          )}
        </main>
      </div>
    </div>
  );
}
