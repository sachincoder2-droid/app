package defpackage;

import android.R;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.InputMethod;
import android.os.Build;
import android.view.inputmethod.EditorInfo;
import java.io.Serializable;

/* JADX INFO: renamed from: Fz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0623Fz0 {
    public final AccessibilityService a;

    public C0623Fz0(AccessibilityService accessibilityService) {
        this.a = accessibilityService;
    }

    public final boolean a() {
        InterfaceC9665zz0 interfaceC9665zz0H = h();
        if (interfaceC9665zz0H instanceof C9129xz0) {
            return true;
        }
        if (interfaceC9665zz0H instanceof C9397yz0) {
            return ((C9397yz0) interfaceC9665zz0H).a == 3;
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(int i, InterfaceC4174fU interfaceC4174fU) {
        C0103Az0 c0103Az0;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        InputMethod.AccessibilityInputConnection accessibilityInputConnection;
        C0623Fz0 c0623Fz0;
        Integer num;
        if (interfaceC4174fU instanceof C0103Az0) {
            c0103Az0 = (C0103Az0) interfaceC4174fU;
            int i2 = c0103Az0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0103Az0.W = i2 - Integer.MIN_VALUE;
            } else {
                c0103Az0 = new C0103Az0(this, interfaceC4174fU);
            }
        } else {
            c0103Az0 = new C0103Az0(this, interfaceC4174fU);
        }
        Object objF = c0103Az0.U;
        XU xu = XU.O;
        int i3 = c0103Az0.W;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    i = c0103Az0.T;
                    InputMethod.AccessibilityInputConnection accessibilityInputConnectionD = U0.d(c0103Az0.S);
                    C0623Fz0 c0623Fz1 = (C0623Fz0) c0103Az0.R;
                    Gg3.i(objF);
                    accessibilityInputConnection = accessibilityInputConnectionD;
                    c0623Fz0 = c0623Fz1;
                } else if (i3 == 2) {
                    num = (Integer) c0103Az0.S;
                    c0623Fz0 = (C0623Fz0) c0103Az0.R;
                    Gg3.i(objF);
                    c0103Az0.R = num;
                    c0103Az0.S = null;
                    c0103Az0.W = 3;
                    objF = c0623Fz0.f(c0103Az0);
                    if (objF == xu) {
                        return xu;
                    }
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    num = (Integer) c0103Az0.R;
                    Gg3.i(objF);
                }
                CharSequence charSequence = (CharSequence) objF;
                return new C5911ly1(num, charSequence != null ? new Integer(charSequence.length()) : null);
            }
            Gg3.i(objF);
            if (Build.VERSION.SDK_INT < 33) {
                return new C5911ly1(null, null);
            }
            InputMethod inputMethodG = g();
            if (inputMethodG == null || (currentInputConnection = inputMethodG.getCurrentInputConnection()) == null) {
                return new C5911ly1(null, null);
            }
            c0103Az0.R = this;
            c0103Az0.S = currentInputConnection;
            c0103Az0.T = i;
            c0103Az0.W = 1;
            objF = f(c0103Az0);
            if (objF == xu) {
                return xu;
            }
            accessibilityInputConnection = currentInputConnection;
            c0623Fz0 = this;
            accessibilityInputConnection.deleteSurroundingText(i, 0);
        } catch (Throwable unused) {
        }
        CharSequence charSequence2 = (CharSequence) objF;
        Integer num2 = charSequence2 != null ? new Integer(charSequence2.length()) : null;
        c0103Az0.R = c0623Fz0;
        c0103Az0.S = num2;
        c0103Az0.W = 2;
        if (R03.b(200L, c0103Az0) == xu) {
            return xu;
        }
        num = num2;
        c0103Az0.R = num;
        c0103Az0.S = null;
        c0103Az0.W = 3;
        objF = c0623Fz0.f(c0103Az0);
        if (objF == xu) {
            return xu;
        }
        CharSequence charSequence3 = (CharSequence) objF;
        return new C5911ly1(num, charSequence3 != null ? new Integer(charSequence3.length()) : null);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(InterfaceC4174fU interfaceC4174fU) {
        C0207Bz0 c0207Bz0;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        C0623Fz0 c0623Fz0;
        CharSequence charSequence;
        if (interfaceC4174fU instanceof C0207Bz0) {
            c0207Bz0 = (C0207Bz0) interfaceC4174fU;
            int i = c0207Bz0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0207Bz0.U = i - Integer.MIN_VALUE;
            } else {
                c0207Bz0 = new C0207Bz0(this, interfaceC4174fU);
            }
        } else {
            c0207Bz0 = new C0207Bz0(this, interfaceC4174fU);
        }
        Object objF = c0207Bz0.S;
        XU xu = XU.O;
        int i2 = c0207Bz0.U;
        if (i2 != 0) {
            if (i2 == 1) {
                c0623Fz0 = c0207Bz0.R;
                Gg3.i(objF);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objF);
            }
            charSequence = (CharSequence) objF;
            if (charSequence == null) {
                return null;
            }
            return Boolean.valueOf(charSequence.length() == 0);
        }
        Gg3.i(objF);
        if (Build.VERSION.SDK_INT < 33) {
            return Boolean.FALSE;
        }
        InputMethod inputMethodG = g();
        if (inputMethodG == null || (currentInputConnection = inputMethodG.getCurrentInputConnection()) == null) {
            return Boolean.FALSE;
        }
        try {
            currentInputConnection.performContextMenuAction(R.id.selectAll);
        } catch (Throwable unused) {
        }
        try {
            currentInputConnection.commitText("", 1, null);
        } catch (Throwable unused2) {
        }
        c0207Bz0.R = this;
        c0207Bz0.U = 1;
        if (R03.b(200L, c0207Bz0) == xu) {
            return xu;
        }
        c0623Fz0 = this;
        c0207Bz0.R = null;
        c0207Bz0.U = 2;
        objF = c0623Fz0.f(c0207Bz0);
        if (objF == xu) {
            return xu;
        }
        charSequence = (CharSequence) objF;
        if (charSequence == null) {
            return null;
        }
        return Boolean.valueOf(charSequence.length() == 0);
    }

    public final boolean d(int i) {
        InputMethod inputMethodG;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        Object nu1;
        if (Build.VERSION.SDK_INT < 33 || (inputMethodG = g()) == null || (currentInputConnection = inputMethodG.getCurrentInputConnection()) == null) {
            return false;
        }
        try {
            currentInputConnection.performContextMenuAction(i);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return !(nu1 instanceof NU1);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0111  */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x0146 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00ed -> B:55:0x0126). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0111 -> B:51:0x0115). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(java.lang.Integer r19, defpackage.InterfaceC4174fU r20) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0623Fz0.e(java.lang.Integer, fU):java.lang.Object");
    }

    public final Object f(AbstractC4710hU abstractC4710hU) {
        if (Build.VERSION.SDK_INT < 33) {
            return null;
        }
        return AbstractC5030if3.h(AbstractC5651l00.b, new C0415Dz0(this, null), abstractC4710hU);
    }

    public final InputMethod g() {
        Object nu1;
        try {
            nu1 = this.a.getInputMethod();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        return U0.f(nu1);
    }

    public final InterfaceC9665zz0 h() {
        InputMethod inputMethodG;
        Object nu1;
        Object nu2;
        Object nu3;
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            return new C9397yz0(1);
        }
        if ((i >= 34) && (inputMethodG = g()) != null) {
            try {
                nu1 = inputMethodG.getCurrentInputEditorInfo();
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            EditorInfo editorInfo = (EditorInfo) nu1;
            try {
                nu2 = Boolean.valueOf(inputMethodG.getCurrentInputStarted());
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj;
            }
            if (((Boolean) nu2).booleanValue() && editorInfo != null) {
                try {
                    nu3 = inputMethodG.getCurrentInputConnection();
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                if (nu3 instanceof NU1) {
                    nu3 = null;
                }
                if (nu3 != null) {
                    int i2 = editorInfo.inputType;
                    int i3 = editorInfo.imeOptions;
                    CharSequence charSequence = editorInfo.hintText;
                    String string = charSequence != null ? charSequence.toString() : null;
                    CharSequence charSequence2 = editorInfo.label;
                    return new C9129xz0(new C0794Hq(i2, i3, string, charSequence2 != null ? charSequence2.toString() : null, editorInfo.fieldName, editorInfo.packageName));
                }
            }
            return new C9397yz0(3);
        }
        return new C9397yz0(2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x0101  */
    /* JADX WARN: Code duplicated, block: B:53:0x0117  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c8 -> B:37:0x00d1). Please report as a decompilation issue!!! */
    public final Object i(String str, InterfaceC4174fU interfaceC4174fU) {
        C0519Ez0 c0519Ez0;
        C0623Fz0 c0623Fz0;
        InputMethod inputMethodG;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        String str2;
        C5766lQ1 c5766lQ1;
        int i;
        C0623Fz0 c0623Fz1;
        int i2;
        C0623Fz0 c0623Fz2;
        String str3;
        C5766lQ1 c5766lQ2;
        int i3;
        C7191qj1 c7191qj1;
        Object objF;
        C7191qj1 c7191qj2;
        C5766lQ1 c5766lQ3;
        int i4;
        int i5;
        String string;
        EnumC1106Kq enumC1106Kq;
        if (interfaceC4174fU instanceof C0519Ez0) {
            c0519Ez0 = (C0519Ez0) interfaceC4174fU;
            int i6 = c0519Ez0.a0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0519Ez0.a0 = i6 - Integer.MIN_VALUE;
                c0623Fz0 = this;
            } else {
                c0623Fz0 = this;
                c0519Ez0 = new C0519Ez0(c0623Fz0, interfaceC4174fU);
            }
        } else {
            c0623Fz0 = this;
            c0519Ez0 = new C0519Ez0(c0623Fz0, interfaceC4174fU);
        }
        Object obj = c0519Ez0.Y;
        XU xu = XU.O;
        int i7 = c0519Ez0.a0;
        EnumC1106Kq enumC1106Kq2 = EnumC1106Kq.R;
        if (i7 == 0) {
            Gg3.i(obj);
            if (Build.VERSION.SDK_INT < 33 || (inputMethodG = g()) == null || (currentInputConnection = inputMethodG.getCurrentInputConnection()) == null) {
                return enumC1106Kq2;
            }
            try {
                currentInputConnection.performContextMenuAction(R.id.selectAll);
            } catch (Throwable unused) {
            }
            str2 = str;
            try {
                currentInputConnection.commitText(str2, 1, null);
            } catch (Throwable unused2) {
            }
            c5766lQ1 = new C5766lQ1();
            c5766lQ1.O = enumC1106Kq2;
            i = 4;
            c0623Fz1 = c0623Fz0;
            i2 = 0;
            if (i2 < i) {
                return c5766lQ1.O;
            }
            c0519Ez0.R = c0623Fz1;
            c0519Ez0.S = str2;
            c0519Ez0.T = c5766lQ1;
            c0519Ez0.U = null;
            c0519Ez0.V = null;
            c0519Ez0.W = i;
            c0519Ez0.X = i2;
            c0519Ez0.a0 = 1;
            if (R03.b(200L, c0519Ez0) == xu) {
                return xu;
            }
            c0623Fz2 = c0623Fz1;
            str3 = str2;
            i3 = i2;
            c5766lQ2 = c5766lQ1;
            c7191qj1 = C7191qj1.Q;
            c0519Ez0.R = c0623Fz2;
            c0519Ez0.S = str3;
            c0519Ez0.T = c5766lQ2;
            c0519Ez0.U = c7191qj1;
            c0519Ez0.V = c5766lQ2;
            c0519Ez0.W = i;
            c0519Ez0.X = i3;
            c0519Ez0.a0 = 2;
            objF = c0623Fz2.f(c0519Ez0);
            if (objF == xu) {
                return xu;
            }
            c7191qj2 = c7191qj1;
            obj = objF;
            c5766lQ3 = c5766lQ2;
            int i8 = i;
            i4 = i3;
            str2 = str3;
            i5 = i8;
        } else if (i7 == 1) {
            i3 = c0519Ez0.X;
            i = c0519Ez0.W;
            c5766lQ2 = c0519Ez0.T;
            str3 = c0519Ez0.S;
            C0623Fz0 c0623Fz3 = c0519Ez0.R;
            Gg3.i(obj);
            c0623Fz2 = c0623Fz3;
            c7191qj1 = C7191qj1.Q;
            c0519Ez0.R = c0623Fz2;
            c0519Ez0.S = str3;
            c0519Ez0.T = c5766lQ2;
            c0519Ez0.U = c7191qj1;
            c0519Ez0.V = c5766lQ2;
            c0519Ez0.W = i;
            c0519Ez0.X = i3;
            c0519Ez0.a0 = 2;
            objF = c0623Fz2.f(c0519Ez0);
            if (objF == xu) {
                return xu;
            }
            c7191qj2 = c7191qj1;
            obj = objF;
            c5766lQ3 = c5766lQ2;
            int i9 = i;
            i4 = i3;
            str2 = str3;
            i5 = i9;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i10 = c0519Ez0.X;
            int i11 = c0519Ez0.W;
            C5766lQ1 c5766lQ4 = c0519Ez0.V;
            C7191qj1 c7191qj3 = c0519Ez0.U;
            C5766lQ1 c5766lQ5 = c0519Ez0.T;
            String str4 = c0519Ez0.S;
            c0623Fz2 = c0519Ez0.R;
            Gg3.i(obj);
            i4 = i10;
            str2 = str4;
            c7191qj2 = c7191qj3;
            i5 = i11;
            c5766lQ3 = c5766lQ4;
            c5766lQ2 = c5766lQ5;
        }
        CharSequence charSequence = (CharSequence) obj;
        c7191qj2.getClass();
        EnumC1106Kq enumC1106Kq3 = EnumC1106Kq.O;
        EnumC1106Kq enumC1106Kq4 = EnumC1106Kq.P;
        if (charSequence == null) {
            enumC1106Kq = enumC1106Kq2;
        } else {
            string = charSequence.toString();
            if (X93.d(string, str2, false)) {
                enumC1106Kq = EnumC1106Kq.Q;
            } else if (X93.b(string).length() - X93.b(str2).length() > 2) {
                enumC1106Kq = enumC1106Kq4;
            } else {
                enumC1106Kq = enumC1106Kq3;
            }
        }
        c5766lQ3.O = enumC1106Kq;
        Object obj2 = c5766lQ2.O;
        if (obj2 != enumC1106Kq3 || obj2 == enumC1106Kq4) {
            return obj2;
        }
        int i12 = i4 + 1;
        i = i5;
        c0623Fz1 = c0623Fz2;
        C5766lQ1 c5766lQ6 = c5766lQ2;
        i2 = i12;
        c5766lQ1 = c5766lQ6;
        if (i2 < i) {
            return c5766lQ1.O;
        }
        c0519Ez0.R = c0623Fz1;
        c0519Ez0.S = str2;
        c0519Ez0.T = c5766lQ1;
        c0519Ez0.U = null;
        c0519Ez0.V = null;
        c0519Ez0.W = i;
        c0519Ez0.X = i2;
        c0519Ez0.a0 = 1;
        if (R03.b(200L, c0519Ez0) == xu) {
            return xu;
        }
        c0623Fz2 = c0623Fz1;
        str3 = str2;
        i3 = i2;
        c5766lQ2 = c5766lQ1;
        c7191qj1 = C7191qj1.Q;
        c0519Ez0.R = c0623Fz2;
        c0519Ez0.S = str3;
        c0519Ez0.T = c5766lQ2;
        c0519Ez0.U = c7191qj1;
        c0519Ez0.V = c5766lQ2;
        c0519Ez0.W = i;
        c0519Ez0.X = i3;
        c0519Ez0.a0 = 2;
        objF = c0623Fz2.f(c0519Ez0);
        if (objF == xu) {
            return xu;
        }
        c7191qj2 = c7191qj1;
        obj = objF;
        c5766lQ3 = c5766lQ2;
        int i13 = i;
        i4 = i3;
        str2 = str3;
        i5 = i13;
        CharSequence charSequence2 = (CharSequence) obj;
        c7191qj2.getClass();
        EnumC1106Kq enumC1106Kq5 = EnumC1106Kq.O;
        EnumC1106Kq enumC1106Kq6 = EnumC1106Kq.P;
        if (charSequence2 == null) {
            enumC1106Kq = enumC1106Kq2;
        } else {
            string = charSequence2.toString();
            if (X93.d(string, str2, false)) {
                enumC1106Kq = EnumC1106Kq.Q;
            } else if (X93.b(string).length() - X93.b(str2).length() > 2) {
                enumC1106Kq = enumC1106Kq6;
            } else {
                enumC1106Kq = enumC1106Kq5;
            }
        }
        c5766lQ3.O = enumC1106Kq;
        Object obj3 = c5766lQ2.O;
        if (obj3 != enumC1106Kq5) {
        }
        return obj3;
    }
}
