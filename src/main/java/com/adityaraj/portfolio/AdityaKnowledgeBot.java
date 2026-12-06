package com.adityaraj.portfolio;

import java.util.*;
import java.util.regex.Pattern;

/**
 * Intelligent Knowledge Engine and NLP intent classifier for Aditya Raj.
 * Contains exhaustive details extracted from his resume, projects, certifications,
 * experience, and social profiles, generating structured answers with actionable links.
 */
public class AdityaKnowledgeBot {

    public record ActionLink(String label, String url, String type) {}
    public record BotResponse(String reply, List<ActionLink> links, List<String> suggestions) {}

    private static final String LINKEDIN_URL = "https://www.linkedin.com/in/iadityaraj1407";
    private static final String GITHUB_URL = "https://github.com/iadityaraj1407";
    private static final String EMAIL_URL = "mailto:iadityaraj1407@gmail.com";
    private static final String PHONE_URL = "tel:+919570119979";
    private static final String RESUME_URL = "/api/resume";

    public static BotResponse answerQuery(String rawQuery) {
        if (rawQuery == null || rawQuery.trim().isEmpty()) {
            return getGreetingResponse();
        }

        String q = rawQuery.trim().toLowerCase();

        // 1. Greetings
        if (matchesAny(q, "hi", "hello", "hey", "hola", "namaste", "greetings", "good morning", "good evening", "what's up", "sup")) {
            return getGreetingResponse();
        }

        // 2. Resume / CV download
        if (matchesAny(q, "resume", "cv", "curriculum vitae", "download resume", "view resume", "pdf", "profile doc")) {
            return new BotResponse(
                "### 📄 Aditya Raj's Resume\n\n" +
                "You can view or download Aditya's official resume directly right here. It highlights his **2+ years of experience** as a Backend / Senior Software Engineer at Capgemini serving 2,000+ users, expertise in Java, Spring Boot, Microservices, GCP, and 60x Airflow pipeline optimization achievements.",
                List.of(
                    new ActionLink("📥 Download Resume (PDF)", RESUME_URL, "download"),
                    new ActionLink("🔗 View LinkedIn Profile", LINKEDIN_URL, "external")
                ),
                List.of("Tell me about his work at Capgemini", "What are his key skills?", "How did he achieve 60x optimization?")
            );
        }

        // 3. Contact & Social Media
        if (matchesAny(q, "contact", "email", "phone", "number", "mobile", "linkedin", "social", "github", "reach", "hire", "call", "location", "address", "city", "bangalore", "bengaluru")) {
            return new BotResponse(
                "### 📬 Get in Touch with Aditya Raj\n\n" +
                "Aditya is currently based in **Bengaluru, Karnataka, India** and is open to opportunities as a **Backend / Senior Software Engineer (Java, Spring Boot, Microservices, GCP)**.\n\n" +
                "- 📧 **Email**: [iadityaraj1407@gmail.com](mailto:iadityaraj1407@gmail.com)\n" +
                "- 📱 **Phone**: [+91 9570119979](tel:+919570119979)\n" +
                "- 💼 **LinkedIn**: [linkedin.com/in/iadityaraj1407](https://www.linkedin.com/in/iadityaraj1407)\n" +
                "- 🐙 **GitHub**: [github.com/iadityaraj1407](https://github.com/iadityaraj1407)\n" +
                "- 📍 **Location**: Bengaluru, Karnataka, India",
                List.of(
                    new ActionLink("📧 Send an Email", EMAIL_URL, "email"),
                    new ActionLink("💼 Connect on LinkedIn", LINKEDIN_URL, "external"),
                    new ActionLink("📞 Call Aditya (+91 9570119979)", PHONE_URL, "tel"),
                    new ActionLink("📄 View Resume", RESUME_URL, "download")
                ),
                List.of("Tell me about his Capgemini experience", "What are his technical skills?", "Show me his projects")
            );
        }

        // 4. 60x Airflow Optimization & Big Achievements
        if (matchesAny(q, "60x", "airflow", "cloud composer", "optimization", "optimise", "pipeline", "speedup", "dag", "performance", "achievement", "award", "champion", "oauth", "graph api")) {
            return new BotResponse(
                "### ⚡ 60x Pipeline Acceleration & Major Achievements\n\n" +
                "Aditya engineered standout performance optimizations and critical migrations at **Capgemini** (Client: APTIV / Versigent):\n\n" +
                "1. 🚀 **60x GCP Data Pipeline Optimization**:\n" +
                "   - Refactored Apache Airflow (Cloud Composer) DAG architecture and parallelized ETL task execution on Google Cloud Platform (GCP).\n" +
                "   - Cut end-to-end processing latency **by 60x (90 minutes down to 90 seconds)**.\n\n" +
                "2. 🛡️ **Microsoft Graph API (OAuth 2.0) Migration**:\n" +
                "   - Migrated legacy SharePoint file-transfer schedulers to **Microsoft Graph API (OAuth 2.0)** ahead of Microsoft's April 2026 legacy authentication deprecation, hardening API security across automated sync jobs.\n\n" +
                "3. 🏆 **Capgemini 'Champion' Award**:\n" +
                "   - Earned the Capgemini 'Champion' recognition for technical delivery across a 20+ member engineering team.\n\n" +
                "4. 🛠️ **Production Reliability & Incident Management**:\n" +
                "   - Resolved **200+ production incidents** via root cause analysis (RCA) and deployed automated safeguards, reducing recurring failures by **30%** while sustaining **99%+ uptime** across 7+ enterprise Java Spring Boot & cloud workflow apps serving **2,000+ users**.",
                List.of(
                    new ActionLink("📄 Verify in Resume", RESUME_URL, "download"),
                    new ActionLink("💼 View Experience on LinkedIn", LINKEDIN_URL, "external")
                ),
                List.of("What is his role at Capgemini?", "What technologies did he use?", "Tell me about his certifications")
            );
        }

        // 5. Work Experience / Companies (Capgemini, Aptiv, Celebal)
        if (matchesAny(q, "experience", "work", "job", "career", "company", "companies", "capgemini", "aptiv", "celebal", "versigent", "senior software engineer", "history", "role", "current role")) {
            return new BotResponse(
                "### 💼 Professional Experience Overview (2+ Years)\n\n" +
                "Aditya Raj is a **Backend / Senior Software Engineer** with expertise across Java, Spring Boot, Microservices, and distributed GCP pipelines:\n\n" +
                "**1. Capgemini — Senior Software Engineer** *(Client: APTIV / Versigent)*\n" +
                "*Bengaluru, India | Jul 2026 – Present*\n" +
                "- Refactored Apache Airflow (Cloud Composer) DAG architecture and parallelized ETL tasks on GCP, cutting latency by **60x (90 minutes to 90 seconds)**.\n" +
                "- Migrated legacy SharePoint file-transfer schedulers to **Microsoft Graph API (OAuth 2.0)** ahead of April 2026 deprecation.\n" +
                "- Maintained and enhanced **7+ enterprise Java Spring Boot & cloud workflow applications** serving **2,000+ users** with **99%+ uptime**.\n" +
                "- Resolved **200+ production incidents** via RCA and automated safeguards, reducing recurring failures by **30%**.\n\n" +
                "**2. Capgemini — Software Engineer** *(Client: APTIV)*\n" +
                "*Bengaluru, India | Oct 2024 – Jun 2026*\n" +
                "- Engineered scalable backend services and business workflow integrations using **Java, Spring Boot, RESTful APIs, and SQL** for **2,000+ enterprise users**.\n" +
                "- Integrated **3+ external REST APIs** and third-party services to automate data ingestion pipelines.\n" +
                "- Reviewed pull requests, enforced OOP standards, and contributed to CI/CD pipelines across a **20+ member engineering team**, earning the **Capgemini 'Champion' recognition**.\n\n" +
                "**3. Celebal Technology — Node.js Developer Intern**\n" +
                "*Remote | Jun 2023 – Aug 2023*\n" +
                "- Developed RESTful backend APIs with **Node.js and Express.js** and designed **MongoDB** document schemas and indexes.\n" +
                "- Applied asynchronous JavaScript (**async/await**) patterns for non-blocking I/O operations.",
                List.of(
                    new ActionLink("📄 View Full Resume", RESUME_URL, "download"),
                    new ActionLink("💼 Visit LinkedIn", LINKEDIN_URL, "external")
                ),
                List.of("Tell me about the 60x Airflow speedup", "What technical skills does he have?", "What projects has he built?")
            );
        }

        // 6. Skills & Tech Stack
        if (matchesAny(q, "skill", "skills", "tech", "stack", "technology", "technologies", "java", "spring", "spring boot", "backend", "frontend", "database", "gcp", "cloud", "react", "node", "express", "mongodb", "sql", "microservice", "tools")) {
            return new BotResponse(
                "### 💻 Technical Skills & Core Competencies\n\n" +
                "Aditya possesses deep backend, cloud, and data engineering proficiency:\n\n" +
                "- ☕ **Programming Languages**: Core Java, SQL, JavaScript (ES6+), HTML5, CSS3\n" +
                "- 🍃 **Backend & Frameworks**: Spring Boot, Spring Framework, Spring MVC, Spring Data JPA, RESTful APIs (REST API), Microservices, JDBC, Node.js, Express.js\n" +
                "- ☁️ **Cloud & Data Engineering**: Google Cloud Platform (GCP), Apache Airflow, Cloud Composer, BigQuery, ETL Data Pipelines, GenAI\n" +
                "- 🗄️ **Databases & Frontend**: Microsoft SQL Server, MongoDB, Relational & NoSQL Schema Design, Query Optimization, React.js\n" +
                "- 🛠️ **Tools & CS Fundamentals**: Git, Postman, CI/CD Pipelines, Data Structures and Algorithms (DSA), Object-Oriented Programming (OOP), Agile / Scrum, Root Cause Analysis (RCA)",
                List.of(
                    new ActionLink("📂 Explore Projects", "#projects", "internal"),
                    new ActionLink("📜 View Certifications", "#certifications", "internal"),
                    new ActionLink("📥 Download Resume", RESUME_URL, "download")
                ),
                List.of("What projects did he build?", "Tell me about his certifications", "What is his experience at Capgemini?")
            );
        }

        // 7. Projects
        if (matchesAny(q, "project", "projects", "portfolio", "employee management", "website", "built", "app", "application")) {
            return new BotResponse(
                "### 🚀 Featured Engineering Projects\n\n" +
                "**1. Employee Management System** *(Node.js, Express.js, MongoDB | Mar 2023)*\n" +
                "- Full-stack employee management application featuring RESTful CRUD APIs and a responsive frontend interface.\n\n" +
                "**2. Cloud Data Pipeline Optimizer** *(GCP, Apache Airflow / Cloud Composer, BigQuery)*\n" +
                "- Production pipeline refactor at enterprise scale.\n" +
                "- Slashed end-to-end processing latency from **90 minutes down to 90 seconds (60x speedup)** by parallelizing DAG tasks.\n\n" +
                "**3. Microsoft Graph API Sync Engine** *(Java, Spring Boot, Microsoft Graph API, OAuth 2.0)*\n" +
                "- Migrated legacy SharePoint file-transfer schedulers to **Microsoft Graph API (OAuth 2.0)** ahead of Microsoft's April 2026 legacy auth deprecation.",
                List.of(
                    new ActionLink("💼 View GitHub Profile", GITHUB_URL, "external"),
                    new ActionLink("📄 View Resume for Details", RESUME_URL, "download")
                ),
                List.of("Tell me about his technical skills", "What certifications does he hold?", "How can I contact Aditya?")
            );
        }

        // 8. Certifications & Achievements
        if (matchesAny(q, "cert", "certification", "certifications", "certified", "azure", "aws", "cloud practitioner", "ai-900", "az-900", "credential", "exam")) {
            return new BotResponse(
                "### 🏆 Certifications & Professional Credentials\n\n" +
                "Aditya holds multiple industry-recognized cloud and software certifications:\n\n" +
                "1. ☕ **Capgemini Certified — Java Full Stack (React)** *(May 2025)*\n" +
                "   - Verified mastery in end-to-end enterprise Java backend, Spring Boot, React, and modern microservice architectures.\n\n" +
                "2. 🤖 **Microsoft Certified: Azure AI Fundamentals (AI-900)**\n" +
                "   - Fundamental concepts of Machine Learning, Artificial Intelligence, computer vision, and NLP on Microsoft Azure.\n\n" +
                "3. ☁️ **Microsoft Certified: Azure Fundamentals (AZ-900)**\n" +
                "   - Cloud computing principles, Azure security, network architecture, and cloud governance.\n\n" +
                "4. 🟧 **AWS Certified Cloud Practitioner**\n" +
                "   - Comprehensive understanding of Amazon Web Services cloud infrastructure, IAM, billing, and core services.\n\n" +
                "5. 🎖️ **Capgemini 'Champion' Award**\n" +
                "   - Honored for exceptional software engineering contributions and client satisfaction on the APTIV account.",
                List.of(
                    new ActionLink("📄 Download Resume with Credentials", RESUME_URL, "download"),
                    new ActionLink("💼 View LinkedIn Licenses", LINKEDIN_URL, "external")
                ),
                List.of("Tell me about his problem solving skills", "Where did he go to college?", "How to hire Aditya?")
            );
        }

        // 9. Education & College
        if (matchesAny(q, "education", "college", "university", "school", "degree", "btech", "b.tech", "study", "studied", "lpu", "lovely professional university", "cgpa", "marks", "gpa", "graduat")) {
            return new BotResponse(
                "### 🎓 Education & Academic Background\n\n" +
                "**Bachelor of Technology (B.Tech) in Computer Engineering**\n" +
                "- 🏛️ **Institution**: Lovely Professional University (LPU), Phagwara, Punjab\n" +
                "- 📅 **Graduation Period**: 2020 – 2024\n" +
                "- 📊 **Academic Score**: **CGPA 7.79 / 10**\n" +
                "- 💡 **Core Coursework**: Data Structures & Algorithms, Object-Oriented Analysis & Design, Database Management Systems (DBMS), Operating Systems, Computer Networks, Cloud Computing, Software Engineering.",
                List.of(
                    new ActionLink("📄 View Resume Document", RESUME_URL, "download"),
                    new ActionLink("💼 Connect on LinkedIn", LINKEDIN_URL, "external")
                ),
                List.of("What are his technical skills?", "Show me his certifications", "Tell me about his work experience")
            );
        }

        // 10. DSA & Problem Solving (LeetCode, GeeksforGeeks)
        if (matchesAny(q, "leetcode", "geeksforgeeks", "gfg", "dsa", "data structures", "algorithm", "algorithms", "problem solving", "competitive")) {
            return new BotResponse(
                "### 🧠 Problem Solving & Algorithmic Foundations\n\n" +
                "Aditya is passionate about algorithmic efficiency and clean data structure design:\n\n" +
                "- 🧩 **LeetCode**: **300+ Problems Solved** across Arrays, Trees, Dynamic Programming, Graphs, and Hash Tables.\n" +
                "- 💻 **GeeksforGeeks**: **200+ Problems Solved** focusing on core algorithm design, recursion, and search/sort optimization.\n" +
                "- ⚡ **Total**: **500+ algorithmic problems solved**, building a rock-solid foundation in writing time- and memory-efficient enterprise code.",
                List.of(
                    new ActionLink("💼 View LinkedIn", LINKEDIN_URL, "external"),
                    new ActionLink("📄 View Resume", RESUME_URL, "download")
                ),
                List.of("What is his tech stack?", "Tell me about his projects", "How can I contact Aditya?")
            );
        }

        // 11. "Who is Aditya?", "About", "Tell me about yourself", "Why hire Aditya"
        if (matchesAny(q, "about", "who is", "tell me about", "summary", "overview", "bio", "yourself", "intro", "introduction", "why hire", "why should i hire")) {
            return new BotResponse(
                "### 👋 Meet Aditya Raj\n\n" +
                "Aditya Raj is a **Backend / Senior Software Engineer** based in **Bengaluru, Karnataka, India**, specializing in **Java, Spring Boot, Microservices, Google Cloud Platform (GCP), and distributed ETL pipelines**.\n\n" +
                "**Key Highlights:**\n" +
                "- 💼 **2+ Years of Enterprise Experience** at **Capgemini** serving **2,000+ users** for global clients (APTIV / Versigent).\n" +
                "- ⚡ **Proven Impact**: Reduced Apache Airflow pipeline latency by **60x (90 mins ➔ 90 secs)**, sustained **99%+ uptime** across 7+ production systems, and resolved **200+ incidents** cutting recurring failures by 30%.\n" +
                "- 🛡️ **Modernization Leader**: Migrated legacy SharePoint file-transfer schedulers to **Microsoft Graph API (OAuth 2.0)** ahead of April 2026 deprecation.\n" +
                "- 📜 **Certified Specialist**: Capgemini Java Full Stack (React), AWS Cloud Practitioner, Azure AZ-900, and Azure AI-900.\n" +
                "- 🧠 **500+ DSA Problems Solved** across LeetCode (300+) & GeeksforGeeks (200+).\n\n" +
                "He combines deep backend architecture and microservices skills with distributed cloud-native reliability.",
                List.of(
                    new ActionLink("📄 Download Full Resume", RESUME_URL, "download"),
                    new ActionLink("💼 Connect on LinkedIn", LINKEDIN_URL, "external"),
                    new ActionLink("📧 Email Aditya", EMAIL_URL, "email")
                ),
                List.of("What is his work experience?", "Tell me about his technical skills", "How to contact Aditya?")
            );
        }

        // Default Fallback with intelligent keywords detection
        return getFallbackResponse(rawQuery);
    }

    private static BotResponse getGreetingResponse() {
        return new BotResponse(
            "### 👋 Hello! I'm Aditya's AI Assistant\n\n" +
            "I know every detail about **Aditya Raj** — his work as **Senior Software Engineer at Capgemini (Client: APTIV / Versigent)**, backend expertise in **Java, Spring Boot, Microservices, GCP & Distributed Pipelines**, major achievements like his **60x Apache Airflow speedup**, certifications, projects, and contact info!\n\n" +
            "What would you like to know about Aditya?",
            List.of(
                new ActionLink("📄 Download Resume", RESUME_URL, "download"),
                new ActionLink("💼 View LinkedIn", LINKEDIN_URL, "external"),
                new ActionLink("📧 Email Aditya", EMAIL_URL, "email")
            ),
            List.of(
                "Tell me about your Capgemini experience",
                "What are your top technical skills?",
                "How did you achieve a 60x pipeline speedup?",
                "What certifications do you have?",
                "How can I contact you?"
            )
        );
    }

    private static BotResponse getFallbackResponse(String query) {
        return new BotResponse(
            "### 💡 Here is what I know regarding \"" + escapeQuery(query) + "\":\n\n" +
            "Aditya Raj is a **Backend / Senior Software Engineer** at **Capgemini** in Bengaluru with 2+ years of enterprise experience building and scaling Java Spring Boot, Microservices, and GCP distributed pipeline systems for 2,000+ users.\n\n" +
            "You can ask me specifically about:\n" +
            "- 💼 **Work Experience**: Capgemini (APTIV / Versigent) & Celebal Technology\n" +
            "- ⚡ **Achievements**: 60x Apache Airflow pipeline optimization, 200+ incidents resolved, SharePoint to Microsoft Graph API (OAuth 2.0) migration\n" +
            "- 🛠️ **Tech Stack**: Java, Spring Boot, Microservices, GCP, Apache Airflow, Cloud Composer, BigQuery, SQL Server, MongoDB, React.js, Node.js\n" +
            "- 📜 **Certifications**: Capgemini Java Full Stack (React), AWS Cloud Practitioner, Azure AZ-900, Azure AI-900\n" +
            "- 🎓 **Education**: B.Tech Computer Engineering at Lovely Professional University (CGPA 7.79)\n" +
            "- 📬 **Contact & Socials**: Email, Phone, LinkedIn, and official Resume PDF.",
            List.of(
                new ActionLink("📄 Download Resume (PDF)", RESUME_URL, "download"),
                new ActionLink("💼 Connect on LinkedIn", LINKEDIN_URL, "external"),
                new ActionLink("📧 Email Aditya", EMAIL_URL, "email")
            ),
            List.of(
                "Tell me about his Capgemini experience",
                "What are his core technical skills?",
                "How did he achieve 60x pipeline speedup?",
                "How can I contact or hire Aditya?"
            )
        );
    }

    private static String escapeQuery(String s) {
        if (s == null) return "";
        return s.replace("<", "&lt;").replace(">", "&gt;");
    }

    private static boolean matchesAny(String text, String... keywords) {
        String lower = text.toLowerCase();
        for (String kw : keywords) {
            String kwLower = kw.toLowerCase();
            if (kwLower.length() <= 3) {
                // Use word boundary for short keywords like "hi", "cv", "app", etc.
                Pattern p = Pattern.compile("\\b" + Pattern.quote(kwLower) + "\\b", Pattern.CASE_INSENSITIVE);
                if (p.matcher(lower).find()) return true;
            } else {
                if (lower.contains(kwLower)) return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String[] testQueries = {
            "Hi there",
            "Tell me about yourself",
            "What did you do at Capgemini?",
            "How did you achieve 60x pipeline optimization?",
            "What are your technical skills?",
            "Tell me about your education and college",
            "What certifications do you have?",
            "How many leetcode problems have you solved?",
            "How can I contact you?",
            "Can I see your resume?"
        };

        for (String query : testQueries) {
            System.out.println("\n==========================================");
            System.out.println("USER: " + query);
            BotResponse resp = answerQuery(query);
            System.out.println("BOT:\n" + resp.reply());
            System.out.println("LINKS: " + resp.links());
            System.out.println("SUGGESTIONS: " + resp.suggestions());
        }
    }
}
