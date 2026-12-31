# KNOX STAR v1.5
Landscape hacker coding assistant. API key + GitHub token stored only on the phone (WebView local storage), never in chat/code.
Providers: Gemini, OpenAI-compatible, Demo.
GitHub: owner/repo/branch settings, browse/open files, push/commit current file, create repo, list my repos.
Auto: ask to make an app -> AI code blocks auto-create a private repo, commit files, push GitHub Actions workflow, build APK, show repo + artifact download link in app. HTML apps are auto-wrapped in a WebView Android project.
Image upload (v1.5): tap PIC in AI chat, pick up to 4 images from gallery, preview/remove them, then SEND. Images are resized on the phone and sent to Gemini vision (inlineData) or an OpenAI-compatible vision model with your prompt, so the AI can look at the picture and design/code a UI/UX in that style. With AUTO REPO on, asking to make an app from the picture also auto-creates the repo and builds the APK.
