import customtkinter as tk


class CustomButton(tk.CTkButton):
    # help define button 
    def __init__(self, *args, **kwargs):
        super().__init__(*args, **kwargs)
        self.configure(
            border_width=0,
            fg_color="#5707CF",          # Main button color
            hover_color="#372776",       # Color when hovering
        )
