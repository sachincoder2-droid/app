package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: qF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7061qF0 {
    public static final Map a;

    static {
        EnumC6257nF0 enumC6257nF0 = EnumC6257nF0.TAB;
        C5911ly1 c5911ly1 = new C5911ly1("tab", enumC6257nF0);
        C5911ly1 c5911ly2 = new C5911ly1("next", enumC6257nF0);
        C5911ly1 c5911ly3 = new C5911ly1("next field", enumC6257nF0);
        EnumC6257nF0 enumC6257nF1 = EnumC6257nF0.SHIFT_TAB;
        C5911ly1 c5911ly4 = new C5911ly1("shift+tab", enumC6257nF1);
        C5911ly1 c5911ly5 = new C5911ly1("tab+shift", enumC6257nF1);
        C5911ly1 c5911ly6 = new C5911ly1("previous field", enumC6257nF1);
        EnumC6257nF0 enumC6257nF2 = EnumC6257nF0.ENTER;
        C5911ly1 c5911ly7 = new C5911ly1("enter", enumC6257nF2);
        C5911ly1 c5911ly8 = new C5911ly1("return", enumC6257nF2);
        C5911ly1 c5911ly9 = new C5911ly1("go", enumC6257nF2);
        EnumC6257nF0 enumC6257nF3 = EnumC6257nF0.SELECT_ALL;
        C5911ly1 c5911ly10 = new C5911ly1("ctrl+a", enumC6257nF3);
        C5911ly1 c5911ly11 = new C5911ly1("select all", enumC6257nF3);
        EnumC6257nF0 enumC6257nF4 = EnumC6257nF0.COPY;
        C5911ly1 c5911ly12 = new C5911ly1("ctrl+c", enumC6257nF4);
        C5911ly1 c5911ly13 = new C5911ly1("copy", enumC6257nF4);
        EnumC6257nF0 enumC6257nF5 = EnumC6257nF0.PASTE;
        C5911ly1 c5911ly14 = new C5911ly1("ctrl+v", enumC6257nF5);
        C5911ly1 c5911ly15 = new C5911ly1("paste", enumC6257nF5);
        EnumC6257nF0 enumC6257nF6 = EnumC6257nF0.CUT;
        C5911ly1 c5911ly16 = new C5911ly1("ctrl+x", enumC6257nF6);
        C5911ly1 c5911ly17 = new C5911ly1("cut", enumC6257nF6);
        EnumC6257nF0 enumC6257nF7 = EnumC6257nF0.BACKSPACE;
        C5911ly1 c5911ly18 = new C5911ly1("backspace", enumC6257nF7);
        C5911ly1 c5911ly19 = new C5911ly1("bksp", enumC6257nF7);
        EnumC6257nF0 enumC6257nF8 = EnumC6257nF0.CLEAR;
        C5911ly1 c5911ly20 = new C5911ly1("clear", enumC6257nF8);
        C5911ly1 c5911ly21 = new C5911ly1("delete all", enumC6257nF8);
        C5911ly1 c5911ly22 = new C5911ly1("ctrl+a+backspace", enumC6257nF8);
        EnumC6257nF0 enumC6257nF9 = EnumC6257nF0.ESCAPE;
        C5911ly1 c5911ly23 = new C5911ly1("esc", enumC6257nF9);
        C5911ly1 c5911ly24 = new C5911ly1("escape", enumC6257nF9);
        EnumC6257nF0 enumC6257nF10 = EnumC6257nF0.UP;
        C5911ly1 c5911ly25 = new C5911ly1("up", enumC6257nF10);
        EnumC6257nF0 enumC6257nF11 = EnumC6257nF0.DOWN;
        C5911ly1 c5911ly26 = new C5911ly1("down", enumC6257nF11);
        EnumC6257nF0 enumC6257nF12 = EnumC6257nF0.LEFT;
        C5911ly1 c5911ly27 = new C5911ly1("left", enumC6257nF12);
        EnumC6257nF0 enumC6257nF13 = EnumC6257nF0.RIGHT;
        C5911ly1 c5911ly28 = new C5911ly1("right", enumC6257nF13);
        C5911ly1 c5911ly29 = new C5911ly1("arrowup", enumC6257nF10);
        C5911ly1 c5911ly30 = new C5911ly1("arrowdown", enumC6257nF11);
        C5911ly1 c5911ly31 = new C5911ly1("arrowleft", enumC6257nF12);
        C5911ly1 c5911ly32 = new C5911ly1("arrowright", enumC6257nF13);
        EnumC6257nF0 enumC6257nF14 = EnumC6257nF0.PAGE_DOWN;
        C5911ly1 c5911ly33 = new C5911ly1("pagedown", enumC6257nF14);
        C5911ly1 c5911ly34 = new C5911ly1("page down", enumC6257nF14);
        C5911ly1 c5911ly35 = new C5911ly1("pgdn", enumC6257nF14);
        EnumC6257nF0 enumC6257nF15 = EnumC6257nF0.PAGE_UP;
        C5911ly1 c5911ly36 = new C5911ly1("pageup", enumC6257nF15);
        C5911ly1 c5911ly37 = new C5911ly1("page up", enumC6257nF15);
        C5911ly1 c5911ly38 = new C5911ly1("pgup", enumC6257nF15);
        EnumC6257nF0 enumC6257nF16 = EnumC6257nF0.UNDO;
        a = PU0.g(c5911ly1, c5911ly2, c5911ly3, c5911ly4, c5911ly5, c5911ly6, c5911ly7, c5911ly8, c5911ly9, c5911ly10, c5911ly11, c5911ly12, c5911ly13, c5911ly14, c5911ly15, c5911ly16, c5911ly17, c5911ly18, c5911ly19, c5911ly20, c5911ly21, c5911ly22, c5911ly23, c5911ly24, c5911ly25, c5911ly26, c5911ly27, c5911ly28, c5911ly29, c5911ly30, c5911ly31, c5911ly32, c5911ly33, c5911ly34, c5911ly35, c5911ly36, c5911ly37, c5911ly38, new C5911ly1("ctrl+z", enumC6257nF16), new C5911ly1("undo", enumC6257nF16));
    }
}
