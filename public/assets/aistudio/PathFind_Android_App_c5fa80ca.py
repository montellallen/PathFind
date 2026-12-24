"""
PathFind - Career GPS & Survival Guide (Android Prototype in Python/Kivy)

How to run on your computer to test:
    pip install kivy
    python pathfind_app.py

How to package as an Android APK:
    Use Buildozer (https://buildozer.readthedocs.io/) on Linux or WSL:
        pip install buildozer
        buildozer init
        # Edit buildozer.spec: set title = PathFind, requirements = python3,kivy
        buildozer -v android debug
"""

from datetime import date
from kivy.app import App
from kivy.core.window import Window
from kivy.uix.boxlayout import BoxLayout
from kivy.uix.gridlayout import GridLayout
from kivy.uix.scrollview import ScrollView
from kivy.uix.screenmanager import ScreenManager, Screen, SlideTransition
from kivy.uix.label import Label
from kivy.uix.button import Button
from kivy.uix.textinput import TextInput
from kivy.uix.spinner import Spinner
from kivy.uix.checkbox import CheckBox

# Mobile-like portrait window size for desktop testing
Window.size = (380, 740)

# Color Palette (Dark modern theme)
BG_COLOR = (0.07, 0.09, 0.13, 1)       # Deep Slate
CARD_COLOR = (0.12, 0.16, 0.22, 1)     # Card Surface
ACCENT_BLUE = (0.20, 0.55, 0.95, 1)    # Primary Action
ACCENT_GREEN = (0.18, 0.72, 0.45, 1)   # Safe / Thriving
ACCENT_AMBER = (0.95, 0.65, 0.15, 1)   # Warning / Moderate
ACCENT_RED = (0.90, 0.28, 0.28, 1)     # High Risk / Danger
TEXT_LIGHT = (0.95, 0.96, 0.98, 1)
TEXT_MUTED = (0.65, 0.70, 0.78, 1)

# ---------------------------------------------------------------------------
# Sample Backend Data (Jacksonville 2026 Baseline: $1,747 avg rent)
# ---------------------------------------------------------------------------
CAREER_DATABASE = [
    {
        "id": "it_helpdesk",
        "field": "I.T.",
        "title": "Tier 1 IT Help Desk",
        "min_age": 18,
        "salary_range": "$42k - $55k/yr",
        "hourly": "$23.00/hr",
        "barrier": "2/5 (Google IT or A+)",
        "danger": 1,
        "stress": 3,
        "survivability": "B- (Roommate advised)",
        "next_step": "CompTIA Security+ (+$15k)",
        "local_resource": "Free A+ Prep at Jax Public Library (LinkedIn Learning)"
    },
    {
        "id": "cyber_analyst",
        "field": "I.T.",
        "title": "Cybersecurity Analyst",
        "min_age": 18,
        "salary_range": "$95k - $130k/yr",
        "hourly": "$53.00/hr",
        "barrier": "4/5 (Security+ & Exp)",
        "danger": 0,
        "stress": 4,
        "survivability": "A+ (Out of Poverty)",
        "next_step": "CISSP / Cloud Security",
        "local_resource": "UWF Florida Cybersecurity Free Training Program"
    },
    {
        "id": "armed_security",
        "field": "Security",
        "title": "Armed Security Officer",
        "min_age": 21,
        "salary_range": "$38k - $50k/yr",
        "hourly": "$20.00/hr",
        "barrier": "2/5 (FL Class D & G)",
        "danger": 3,
        "stress": 3,
        "survivability": "C+ (High Rent Burden)",
        "next_step": "Security Supervisor / PI License",
        "local_resource": "Local Class D/G training centers in Duval County"
    },
    {
        "id": "retail_youth",
        "field": "Retail / Service",
        "title": "Retail Associate (Youth)",
        "min_age": 14,
        "salary_range": "$25k - $31k/yr",
        "hourly": "$14.00/hr",
        "barrier": "1/5 (No Experience)",
        "danger": 1,
        "stress": 4,
        "survivability": "D (Not for solo rent)",
        "next_step": "Shift Lead or IT Prep Course",
        "local_resource": "DCPS Career Academies / Free Coding Clubs"
    },
    {
        "id": "patient_transport",
        "field": "Medical",
        "title": "Patient Transport",
        "min_age": 18,
        "salary_range": "$34k - $40k/yr",
        "hourly": "$17.50/hr",
        "barrier": "1/5 (No Exp + BLS)",
        "danger": 2,
        "stress": 3,
        "survivability": "C (Entry Hospital Foot)",
        "next_step": "Pharmacy Tech or CNA Cert",
        "local_resource": "FSCJ Workforce Training & Baptist Health"
    },
]


def calculate_age(birth_year, birth_month, birth_day):
    """Calculate user age accurately from birth date."""
    today = date.today()
    return today.year - birth_year - ((today.month, today.day) < (birth_month, birth_day))


def get_florida_labor_rule(age):
    """Return Florida Minor Labor Law filtering notice based on age."""
    if age < 14:
        return "Under 14: Too young for most standard jobs. Explore free learning paths!"
    elif age <= 15:
        return "FL Law (14-15): Max 15 hrs/wk during school. Non-hazardous roles only."
    elif age <= 17:
        return "FL Law (16-17): Max 30 hrs/wk during school (unless Parental Waiver signed)."
    else:
        return "18+ Adult: Full-time hours unlocked. All career ladders available."


# ---------------------------------------------------------------------------
# Screen 1: Onboarding / Age-Gate Login
# ---------------------------------------------------------------------------
class OnboardingScreen(Screen):
    def __init__(self, **kwargs):
        super().__init__(**kwargs)
        layout = BoxLayout(orientation="vertical", padding=24, spacing=14)

        title = Label(
            text="PathFind",
            font_size="34sp",
            bold=True,
            color=ACCENT_BLUE,
            size_hint_y=None,
            height=50
        )
        subtitle = Label(
            text="Your GPS Out of Poverty\nJacksonville, FL Edition",
            font_size="15sp",
            color=TEXT_MUTED,
            halign="center",
            size_hint_y=None,
            height=45
        )

        # Birthdate inputs
        dob_label = Label(
            text="Enter Your Birth Date (for FL Age-Gate):",
            font_size="14sp",
            color=TEXT_LIGHT,
            size_hint_y=None,
            height=30
        )
        dob_row = BoxLayout(orientation="horizontal", spacing=8, size_hint_y=None, height=44)
        self.month_input = TextInput(hint_text="MM", input_filter="int", multiline=False, halign="center")
        self.day_input = TextInput(hint_text="DD", input_filter="int", multiline=False, halign="center")
        self.year_input = TextInput(hint_text="YYYY", input_filter="int", multiline=False, halign="center")
        dob_row.add_widget(self.month_input)
        dob_row.add_widget(self.day_input)
        dob_row.add_widget(self.year_input)

        # Zip Code
        zip_label = Label(
            text="Zip Code (for local rent & resources):",
            font_size="14sp",
            color=TEXT_LIGHT,
            size_hint_y=None,
            height=30
        )
        self.zip_input = TextInput(text="32202", input_filter="int", multiline=False, size_hint_y=None, height=44)

        # Status Spinner
        status_label = Label(
            text="Current Situation:",
            font_size="14sp",
            color=TEXT_LIGHT,
            size_hint_y=None,
            height=30
        )
        self.status_spinner = Spinner(
            text="Looking for a career pivot",
            values=(
                "Still in school (Middle/High)",
                "Just graduated / Starting out",
                "Looking for a career pivot",
                "Unemployed & need a job today",
            ),
            size_hint_y=None,
            height=44
        )

        self.error_label = Label(text="", color=ACCENT_RED, font_size="13sp", size_hint_y=None, height=28)

        start_btn = Button(
            text="Start My Path",
            background_color=ACCENT_BLUE,
            background_normal="",
            font_size="17sp",
            bold=True,
            size_hint_y=None,
            height=50
        )
        start_btn.bind(on_release=self.on_continue)

        layout.add_widget(Label(size_hint_y=0.2))
        layout.add_widget(title)
        layout.add_widget(subtitle)
        layout.add_widget(dob_label)
        layout.add_widget(dob_row)
        layout.add_widget(zip_label)
        layout.add_widget(self.zip_input)
        layout.add_widget(status_label)
        layout.add_widget(self.status_spinner)
        layout.add_widget(self.error_label)
        layout.add_widget(start_btn)
        layout.add_widget(Label(size_hint_y=0.3))
        self.add_widget(layout)

    def on_continue(self, instance):
        try:
            m = int(self.month_input.text)
            d = int(self.day_input.text)
            y = int(self.year_input.text)
            age = calculate_age(y, m, d)
            if age < 10 or age > 110:
                raise ValueError("Invalid age")
        except Exception:
            self.error_label.text = "Please enter a valid birth date (MM / DD / YYYY)."
            return

        app = App.get_running_app()
        app.user_age = age
        app.user_zip = self.zip_input.text.strip() or "32202"
        app.user_status = self.status_spinner.text

        self.manager.transition = SlideTransition(direction="left")
        self.manager.current = "home"
        self.manager.get_screen("home").refresh_content()


# ---------------------------------------------------------------------------
# Screen 2: Home - Career Paths & Reality Metrics
# ---------------------------------------------------------------------------
class HomeScreen(Screen):
    def __init__(self, **kwargs):
        super().__init__(**kwargs)
        self.root_layout = BoxLayout(orientation="vertical", padding=14, spacing=10)

        self.header_label = Label(
            text="PathFind Dashboard",
            font_size="22sp",
            bold=True,
            color=TEXT_LIGHT,
            size_hint_y=None,
            height=36
        )
        self.law_banner = Label(
            text="",
            font_size="12sp",
            color=ACCENT_AMBER,
            halign="center",
            valign="middle",
            size_hint_y=None,
            height=42
        )
        self.law_banner.bind(size=self.law_banner.setter("text_size"))

        # Scrollable list of careers
        self.scroll = ScrollView()
        self.cards_layout = BoxLayout(orientation="vertical", spacing=10, size_hint_y=None)
        self.cards_layout.bind(minimum_height=self.cards_layout.setter("height"))
        self.scroll.add_widget(self.cards_layout)

        # Bottom Navigation Bar
        nav_bar = BoxLayout(orientation="horizontal", spacing=8, size_hint_y=None, height=48)
        self.compare_btn = Button(
            text="Compare Selected (0)",
            background_color=ACCENT_GREEN,
            background_normal="",
            bold=True
        )
        self.compare_btn.bind(on_release=self.go_to_compare)
        back_btn = Button(
            text="Profile",
            size_hint_x=0.35,
            background_color=CARD_COLOR,
            background_normal=""
        )
        back_btn.bind(on_release=lambda x: setattr(self.manager, "current", "onboarding"))

        nav_bar.add_widget(back_btn)
        nav_bar.add_widget(self.compare_btn)

        self.root_layout.add_widget(self.header_label)
        self.root_layout.add_widget(self.law_banner)
        self.root_layout.add_widget(self.scroll)
        self.root_layout.add_widget(nav_bar)
        self.add_widget(self.root_layout)

    def refresh_content(self):
        app = App.get_running_app()
        self.cards_layout.clear_widgets()
        app.selected_career_ids = []
        self.update_compare_button()

        self.header_label.text = f"Paths for Age {app.user_age} (Zip {app.user_zip})"
        self.law_banner.text = get_florida_labor_rule(app.user_age)

        # Filter careers legal for user's age
        available_careers = [c for c in CAREER_DATABASE if app.user_age >= c["min_age"]]

        if not available_careers:
            self.cards_layout.add_widget(Label(
                text="No jobs unlocked for your age yet.\nCheck out free learning paths at Jax Library!",
                halign="center",
                size_hint_y=None,
                height=100
            ))
            return

        for career in available_careers:
            card = self.build_career_card(career)
            self.cards_layout.add_widget(card)

    def build_career_card(self, career):
        box = BoxLayout(orientation="vertical", padding=10, spacing=4, size_hint_y=None, height=138)

        # Top Row: Title + Checkbox to compare
        top_row = BoxLayout(orientation="horizontal", size_hint_y=None, height=28)
        title_lbl = Label(
            text=f"[b]{career['title']}[/b]  ({career['field']})",
            markup=True,
            color=TEXT_LIGHT,
            halign="left",
            valign="middle"
        )
        title_lbl.bind(size=title_lbl.setter("text_size"))

        chk = CheckBox(size_hint_x=None, width=32)
        chk.bind(active=lambda cb, val, cid=career["id"]: self.on_toggle_select(cid, val))

        top_row.add_widget(title_lbl)
        top_row.add_widget(chk)

        pay_lbl = Label(
            text=f"Pay: {career['salary_range']}  |  Barrier: {career['barrier']}",
            font_size="12sp",
            color=ACCENT_GREEN,
            halign="left",
            size_hint_y=None,
            height=20
        )
        pay_lbl.bind(size=pay_lbl.setter("text_size"))

        stats_lbl = Label(
            text=f"Danger: {career['danger']}/5   Stress: {career['stress']}/5   Survivability: {career['survivability']}",
            font_size="12sp",
            color=ACCENT_AMBER,
            halign="left",
            size_hint_y=None,
            height=22
        )
        stats_lbl.bind(size=stats_lbl.setter("text_size"))

        next_lbl = Label(
            text=f"Next Level: {career['next_step']}\nFree Fuel: {career['local_resource']}",
            font_size="11sp",
            color=TEXT_MUTED,
            halign="left",
            size_hint_y=None,
            height=36
        )
        next_lbl.bind(size=next_lbl.setter("text_size"))

        box.add_widget(top_row)
        box.add_widget(pay_lbl)
        box.add_widget(stats_lbl)
        box.add_widget(next_lbl)
        return box

    def on_toggle_select(self, career_id, is_active):
        app = App.get_running_app()
        if is_active:
            if career_id not in app.selected_career_ids and len(app.selected_career_ids) < 4:
                app.selected_career_ids.append(career_id)
        else:
            if career_id in app.selected_career_ids:
                app.selected_career_ids.remove(career_id)
        self.update_compare_button()

    def update_compare_button(self):
        count = len(App.get_running_app().selected_career_ids)
        self.compare_btn.text = f"Compare Selected ({count}/4)"

    def go_to_compare(self, instance):
        if not App.get_running_app().selected_career_ids:
            return
        self.manager.transition = SlideTransition(direction="left")
        self.manager.current = "compare"
        self.manager.get_screen("compare").refresh_comparison()


# ---------------------------------------------------------------------------
# Screen 3: Side-by-Side Career Comparison
# ---------------------------------------------------------------------------
class CompareScreen(Screen):
    def __init__(self, **kwargs):
        super().__init__(**kwargs)
        self.layout = BoxLayout(orientation="vertical", padding=14, spacing=10)

        header = Label(
            text="Battle of the Careers",
            font_size="22sp",
            bold=True,
            color=ACCENT_BLUE,
            size_hint_y=None,
            height=40
        )

        self.scroll = ScrollView()
        self.grid = GridLayout(cols=1, spacing=8, size_hint_y=None)
        self.grid.bind(minimum_height=self.grid.setter("height"))
        self.scroll.add_widget(self.grid)

        back_btn = Button(
            text="Back to Paths",
            background_color=CARD_COLOR,
            background_normal="",
            size_hint_y=None,
            height=48
        )
        back_btn.bind(on_release=self.go_back)

        self.layout.add_widget(header)
        self.layout.add_widget(self.scroll)
        self.layout.add_widget(back_btn)
        self.add_widget(self.layout)

    def refresh_comparison(self):
        app = App.get_running_app()
        self.grid.clear_widgets()
        selected = [c for c in CAREER_DATABASE if c["id"] in app.selected_career_ids]
        self.grid.cols = len(selected) if selected else 1

        for c in selected:
            col = BoxLayout(orientation="vertical", spacing=6, padding=6, size_hint_y=None, height=340)
            col.add_widget(Label(text=f"[b]{c['title']}[/b]", markup=True, color=ACCENT_BLUE, size_hint_y=None, height=40))
            col.add_widget(Label(text=f"Pay:\n{c['salary_range']}", halign="center", color=ACCENT_GREEN, size_hint_y=None, height=44))
            col.add_widget(Label(text=f"Danger:\n{c['danger']}/5", halign="center", color=ACCENT_RED, size_hint_y=None, height=44))
            col.add_widget(Label(text=f"Stress:\n{c['stress']}/5", halign="center", color=ACCENT_AMBER, size_hint_y=None, height=44))
            col.add_widget(Label(text=f"Survivability:\n{c['survivability']}", halign="center", color=TEXT_LIGHT, size_hint_y=None, height=50))
            col.add_widget(Label(text=f"Next Step:\n{c['next_step']}", halign="center", font_size="11sp", color=TEXT_MUTED, size_hint_y=None, height=60))
            self.grid.add_widget(col)

    def go_back(self, instance):
        self.manager.transition = SlideTransition(direction="right")
        self.manager.current = "home"


# ---------------------------------------------------------------------------
# Main App Entry Point
# ---------------------------------------------------------------------------
class PathFindApp(App):
    user_age = 18
    user_zip = "32202"
    user_status = "Looking for a career pivot"
    selected_career_ids = []

    def build(self):
        Window.clearcolor = BG_COLOR
        sm = ScreenManager()
        sm.add_widget(OnboardingScreen(name="onboarding"))
        sm.add_widget(HomeScreen(name="home"))
        sm.add_widget(CompareScreen(name="compare"))
        return sm


if __name__ == "__main__":
    PathFindApp().run()