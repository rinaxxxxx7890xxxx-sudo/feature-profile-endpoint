package com.example

import io.ktor.server.http.content.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.io.File
import java.util.UUID

fun Application.configureRouting() {
    val portfolioDir = File("build/generated-portfolios").apply {
        mkdirs()
    }

    routing {
        staticFiles("/portfolios", portfolioDir)

        post("/profile") {
            val request = call.receive<ProfileRequest>()
            println("受信: $request")
            val name = request.name.escapeHtml()
            val role = request.role.escapeHtml()
            val iconUrl = request.iconUrl.escapeHtml()
            val bio = request.bio.escapeHtml()
            val experience = request.experience.escapeHtml()
            val github = request.github.escapeHtml()
            val zenn = request.zenn.escapeHtml()
            val email = request.email.escapeHtml()
            val skillTags = request.skills.toHtmlTags()
            val projectCards = request.projects.toProjectCards()
            val iconHtml = request.toIconHtml()
            val html = """
                <!DOCTYPE html>
                <html lang="ja">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>${name}のポートフォリオ</title>
                    <style>
                        body {
                            margin: 0;
                            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
                            background: #f7f8fb;
                            color: #1f2937;
                        }
            
                        .hero {
                            padding: 88px 24px 72px;
                            background: linear-gradient(135deg, #111827, #2563eb);
                            color: white;
                        }
            
                        .hero-inner {
                            max-width: 960px;
                            margin: 0 auto;
                            display: grid;
                            grid-template-columns: 128px minmax(0, 1fr);
                            gap: 32px;
                            align-items: center;
                        }

                        .avatar,
                        .avatar-placeholder {
                            width: 128px;
                            height: 128px;
                            border-radius: 50%;
                            border: 4px solid rgba(255, 255, 255, 0.72);
                            box-shadow: 0 20px 48px rgba(0, 0, 0, 0.24);
                        }

                        .avatar {
                            object-fit: cover;
                            background: white;
                        }

                        .avatar-placeholder {
                            display: flex;
                            align-items: center;
                            justify-content: center;
                            background: rgba(255, 255, 255, 0.16);
                            color: white;
                            font-size: 42px;
                            font-weight: 800;
                        }

                        .hero h1 {
                            margin: 0;
                            font-size: 56px;
                            line-height: 1.05;
                        }

                        .role {
                            margin: 0 0 16px;
                            font-size: 18px;
                            font-weight: 700;
                            letter-spacing: 0.04em;
                            opacity: 0.86;
                        }
            
                        .hero p {
                            max-width: 680px;
                            margin-top: 20px;
                            font-size: 18px;
                            line-height: 1.8;
                            opacity: 0.9;
                        }
            
                        .container {
                            max-width: 960px;
                            margin: 0 auto;
                            padding: 48px 24px;
                        }
            
                        .grid {
                            display: grid;
                            grid-template-columns: repeat(2, minmax(0, 1fr));
                            gap: 24px;
                        }

                        .section {
                            background: white;
                            border: 1px solid #e5e7eb;
                            border-radius: 14px;
                            padding: 32px;
                            margin-bottom: 24px;
                            box-shadow: 0 16px 40px rgba(15, 23, 42, 0.08);
                        }

                        .section.wide {
                            grid-column: 1 / -1;
                        }
            
                        .section h2 {
                            margin-top: 0;
                            font-size: 24px;
                            border-left: 4px solid #2563eb;
                            padding-left: 12px;
                        }

                        .section p {
                            line-height: 1.8;
                        }

                        .tags {
                            display: flex;
                            flex-wrap: wrap;
                            gap: 10px;
                        }

                        .tag {
                            display: inline-flex;
                            align-items: center;
                            min-height: 34px;
                            padding: 0 14px;
                            border-radius: 999px;
                            background: #eff6ff;
                            color: #1d4ed8;
                            font-weight: 700;
                        }

                        .projects {
                            display: grid;
                            grid-template-columns: repeat(2, minmax(0, 1fr));
                            gap: 16px;
                        }

                        .project {
                            padding: 18px;
                            border: 1px solid #e5e7eb;
                            border-radius: 12px;
                            background: #f9fafb;
                            font-weight: 700;
                        }
            
                        .links {
                            display: flex;
                            gap: 16px;
                            flex-wrap: wrap;
                        }
            
                        .links a {
                            display: inline-block;
                            padding: 12px 20px;
                            border-radius: 999px;
                            background: #2563eb;
                            color: white;
                            text-decoration: none;
                            font-weight: bold;
                        }
            
                        .links a:hover {
                            background: #1d4ed8;
                        }
            
                        footer {
                            text-align: center;
                            padding: 32px;
                            color: #666;
                        }
            
                        @media (max-width: 600px) {
                            .hero-inner {
                                grid-template-columns: 1fr;
                                gap: 24px;
                            }

                            .avatar,
                            .avatar-placeholder {
                                width: 96px;
                                height: 96px;
                            }

                            .hero h1 {
                                font-size: 32px;
                            }
            
                            .grid,
                            .projects {
                                grid-template-columns: 1fr;
                            }

                            .section {
                                padding: 24px;
                            }
                        }
                    </style>
                </head>
                <body>
                    <header class="hero">
                        <div class="hero-inner">
                            ${iconHtml}
                            <div>
                                <p class="role">${role}</p>
                                <h1>${name}</h1>
                                <p>${bio}</p>
                            </div>
                        </div>
                    </header>
            
                    <main class="container">
                        <div class="grid">
                            <section class="section">
                                <h2>Skills</h2>
                                <div class="tags">${skillTags}</div>
                            </section>

                            <section class="section">
                                <h2>Contact</h2>
                                <p>${email}</p>
                                <div class="links">
                                    <a href="${github}" target="_blank">GitHub</a>
                                    <a href="${zenn}" target="_blank">Zenn</a>
                                </div>
                            </section>

                            <section class="section wide">
                                <h2>Projects</h2>
                                <div class="projects">${projectCards}</div>
                            </section>

                            <section class="section wide">
                                <h2>Experience</h2>
                                <p>${experience}</p>
                            </section>
                        </div>
                    </main>
            
                    <footer>
                        Generated by Portfolio Generator
                    </footer>
                </body>
                </html>
            """.trimIndent()
            val fileName = "portfolio-${UUID.randomUUID()}.html"
            File(portfolioDir, fileName).writeText(html)
//            val url = "http://127.0.0.1:8080/portfolios/$fileName"
            val url = "http://10.0.2.2:8080/portfolios/$fileName"
            call.respond(PortfolioResponse(url = url, html = html))
        
        }
    }
}

private fun String.toHtmlTags(): String {
    val tags = split(",", "、", "\n")
        .map { it.trim() }
        .filter { it.isNotBlank() }

    return if (tags.isEmpty()) {
        """<span class="tag">Kotlin</span>"""
    } else {
        tags.joinToString("") { """<span class="tag">${it.escapeHtml()}</span>""" }
    }
}

private fun String.toProjectCards(): String {
    val projects = split(",", "、", "\n")
        .map { it.trim() }
        .filter { it.isNotBlank() }

    return if (projects.isEmpty()) {
        """<div class="project">Portfolio Generator</div>"""
    } else {
        projects.joinToString("") { """<div class="project">${it.escapeHtml()}</div>""" }
    }
}

private fun ProfileRequest.toIconHtml(): String {
    val escapedIconUrl = iconUrl.escapeHtml()
    if (escapedIconUrl.isNotBlank()) {
        return """<img class="avatar" src="$escapedIconUrl" alt="${name.escapeHtml()}のアイコン">"""
    }

    val initial = name.trim().firstOrNull()?.toString()?.escapeHtml() ?: "P"
    return """<div class="avatar-placeholder">$initial</div>"""
}

private fun String.escapeHtml(): String =
    replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")
        .replace("'", "&#39;")
