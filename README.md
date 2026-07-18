# HTTPReconTool

A Java-based HTTP reconnaissance tool designed for 
the information gathering phase of penetration testing 
engagements. The tool performs passive reconnaissance 
by analyzing HTTP response headers to identify server 
technologies and security misconfigurations.

---

## Features

- HTTP response code analysis
- Full HTTP header enumeration
- Server technology fingerprinting
- Security header compliance testing
- Automated vulnerability flagging
- Detailed report generation to recon_report.txt

---

## Requirements

- Java JDK 11+
- Git

---

## Installation

git clone https://github.com/is-muriuki/HTTPReconTool.git
cd HTTPReconTool
javac HTTPRecon.java
java HTTPRecon

---

## Security Headers Tested

| Header                    | Risk if Missing |
|---------------------------|-----------------|
| X-Frame-Options           | Clickjacking    |
| X-XSS-Protection          | XSS Attacks     |
| Strict-Transport-Security | MITM Attacks    |
| Content-Security-Policy   | Data Injection  |
| X-Content-Type-Options    | MIME Sniffing   |

---

## Methodology

Follows OWASP Testing Guide OTG-INFO-002 for HTTP
header analysis and information gathering.

---

## Disclaimer

This tool is intended for authorized security testing
only. Always obtain written permission before testing
any system you do not own. Unauthorized use is illegal.

---

## Author

Isaac Muriuki
Penetration Tester | Security Researcher
GitHub: https://github.com/is-muriuki

