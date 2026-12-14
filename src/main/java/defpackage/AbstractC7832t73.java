package defpackage;

/* JADX INFO: renamed from: t73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7832t73 {
    public static final C8128uE0 a = new C8128uE0();

    public static final AbstractC2902ai1 a(InterfaceC4458gY interfaceC4458gY, int i) {
        AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) interfaceC4458gY).O.T;
        if (abstractC2902ai1 == null || (abstractC2902ai1.R & i) == 0) {
            return null;
        }
        while (abstractC2902ai1 != null) {
            int i2 = abstractC2902ai1.Q;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return abstractC2902ai1;
            }
            abstractC2902ai1 = abstractC2902ai1.T;
        }
        return null;
    }

    public static boolean b(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt != ')' || (i2 = i2 - 1) != 0 || i3 == str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return AbstractC2894ag3.b(AbstractC5868ln2.s0(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static DR0 c(S7 s7) {
        DR0 ar0;
        if (s7 instanceof R7) {
            String string = AbstractC5868ln2.s0(((R7) s7).a).toString();
            String strA = AbstractC8698wM2.a(string);
            if (strA != null) {
                return new AR0(AbstractC6079mb1.e("the eyes model was handed a placeholder too (", strA, ")"));
            }
            if (string.length() == 0) {
                return new C9520zR0("an empty description");
            }
            if (string.length() > 2400) {
                String strSubstring = string.substring(0, 2400);
                int iP = AbstractC5868ln2.P(strSubstring, ' ', 0, 6);
                if (iP > 2320) {
                    strSubstring = strSubstring.substring(0, iP);
                }
                string = AbstractC3708dj.j(AbstractC5868ln2.u0(strSubstring).toString(), " …");
            }
            ar0 = new BR0(string);
        } else {
            if (!(s7 instanceof Q7)) {
                if (s7 instanceof P7) {
                    return new C9520zR0("stopped");
                }
                throw new C6288nN();
            }
            Q7 q7 = (Q7) s7;
            int i = q7.d;
            String str = q7.b;
            if (i == 413) {
                return new C9520zR0("too large: ".concat(AbstractC5868ln2.p0(120, str)));
            }
            EnumC6297nP0 enumC6297nP0 = EnumC6297nP0.R;
            EnumC6297nP0 enumC6297nP1 = q7.a;
            if (enumC6297nP1 == enumC6297nP0 || enumC6297nP1 == EnumC6297nP0.a0 || enumC6297nP1 == EnumC6297nP0.S) {
                ar0 = new AR0(enumC6297nP1 + ": " + AbstractC5868ln2.p0(120, str));
            } else {
                ar0 = new C9520zR0(enumC6297nP1 + ": " + AbstractC5868ln2.p0(120, str));
            }
        }
        return ar0;
    }
}
