# Screenshots

Drop your screenshots here with these exact filenames so they show up in the main README:

- `login.png` — Login page
- `admin-dashboard.png` — Admin dashboard with stat cards
- `admin-students.png` — Admin students table + add-student form
- `student-dashboard.png` — Student profile dashboard
- `faculty-dashboard.png` — Faculty profile dashboard
- `swagger.png` — Swagger UI showing the API endpoints

## How to capture good screenshots

1. Run the project (`docker compose up --build`)
2. Open `http://localhost:3000`, log in with each role, and use your OS/browser screenshot tool
   - Windows: `Win + Shift + S`
   - Mac: `Cmd + Shift + 4`
3. Crop tight to the browser window (no desktop background)
4. Save as PNG, ~1200px wide is plenty — keep file sizes small (<500KB each) so the repo stays light
5. Save them into this folder with the filenames above, then commit:
   ```bash
   git add docs/screenshots
   git commit -m "Add UI screenshots"
   git push
   ```
