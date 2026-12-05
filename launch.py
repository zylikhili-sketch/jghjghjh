"""Local development launcher. Requires Java 21 and Gradle 8.8 on PATH."""
import pathlib, shutil, subprocess, tkinter as tk
from tkinter import ttk, messagebox
ROOT=pathlib.Path(__file__).resolve().parent
app=tk.Tk(); app.title('Lynui Client | Version selector');app.geometry('420x235');app.configure(bg='#151827')
version=tk.StringVar(value='1.21.1')
tk.Label(app,text='LYNUI CLIENT',font=('Arial',24,'bold'),fg='#B89AFF',bg='#151827').pack(pady=(20,4))
tk.Label(app,text='Choose Minecraft version before startup',fg='#E0E2F2',bg='#151827').pack()
ttk.Combobox(app,textvariable=version,values=['1.21.1','1.21'],state='readonly',width=20).pack(pady=10)
def run(task):
    gradle=shutil.which('gradle') or shutil.which('gradle.bat')
    if not gradle: messagebox.showerror('Gradle required','Install Gradle 8.8 and Java 21 first.');return
    try: subprocess.Popen([gradle,task,'-Pmc='+version.get()],cwd=ROOT)
    except OSError as exc: messagebox.showerror('Launch failed',str(exc))
ttk.Button(app,text='Build JAR',command=lambda:run('build')).pack(pady=3)
ttk.Button(app,text='Launch development Minecraft',command=lambda:run('runClient')).pack(pady=3)
tk.Label(app,text='Development environment; use official launcher for multiplayer.',fg='#A0A8BD',bg='#151827',font=('Arial',8)).pack(pady=8)
app.mainloop()
