package defpackage;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: lG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5725lG0 {
    public final MayaAccessibilityService a;

    public C5725lG0(MayaAccessibilityService mayaAccessibilityService) {
        this.a = mayaAccessibilityService;
    }

    public static String p(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2) {
        Object nu1;
        Object nu2;
        String string;
        CharSequence text;
        try {
            CharSequence hintText = accessibilityNodeInfo.getHintText();
            nu1 = hintText != null ? hintText.toString() : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        try {
            AccessibilityNodeInfo labeledBy = accessibilityNodeInfo.getLabeledBy();
            nu2 = (labeledBy == null || (text = labeledBy.getText()) == null) ? null : text.toString();
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        String str2 = (String) nu2;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String string2 = contentDescription != null ? contentDescription.toString() : null;
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        Iterator it = AbstractC6820pM.i(str, str2, string2, viewIdResourceName != null ? AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName) : null).iterator();
        do {
            if (!it.hasNext()) {
                string = null;
                break;
            }
            String str3 = (String) it.next();
            if (str3 == null || (string = AbstractC5868ln2.s0(str3.replace('\n', ' ')).toString()) == null || string.length() <= 0) {
                string = null;
            }
        } while (string == null);
        String strP0 = string != null ? AbstractC5868ln2.p0(40, string) : null;
        if (strP0 != null) {
            return AbstractC6079mb1.e("'", strP0, "'");
        }
        return i >= 0 ? AbstractC1258Mc0.h(i + 1, i2, "field ", "/") : "field";
    }

    public static /* synthetic */ String q(C5725lG0 c5725lG0, AccessibilityNodeInfo accessibilityNodeInfo) {
        c5725lG0.getClass();
        return p(accessibilityNodeInfo, -1, 0);
    }

    public static VF0 r(String str) {
        return new VF0(AbstractC3708dj.j(str, " ke liye koi field focused nahi hai — pehle field pe tap karo ya 'tab' se field pe jao"), "not_found", false);
    }

    public static boolean w(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2) {
        Object nu1;
        Bundle bundle = new Bundle();
        bundle.putInt("ACTION_ARGUMENT_SELECTION_START_INT", i);
        bundle.putInt("ACTION_ARGUMENT_SELECTION_END_INT", i2);
        try {
            nu1 = Boolean.valueOf(accessibilityNodeInfo.performAction(131072, bundle));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static String x(AccessibilityNodeInfo accessibilityNodeInfo) {
        try {
            accessibilityNodeInfo.refresh();
        } catch (Throwable unused) {
        }
        if (accessibilityNodeInfo.isShowingHintText()) {
            return "";
        }
        CharSequence text = accessibilityNodeInfo.getText();
        String string = text != null ? text.toString() : null;
        return string == null ? "" : string;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0119 -> B:60:0x011c). Please report as a decompilation issue!!! */
    public final Object a(EnumC6257nF0 enumC6257nF0, int i, InterfaceC4174fU interfaceC4174fU) {
        WF0 wf0;
        int i2;
        C5725lG0 c5725lG0;
        int i3;
        int i4;
        int i5;
        EnumC6257nF0 enumC6257nF1;
        int i6;
        Object nu1;
        if (interfaceC4174fU instanceof WF0) {
            wf0 = (WF0) interfaceC4174fU;
            int i7 = wf0.Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                wf0.Z = i7 - Integer.MIN_VALUE;
            } else {
                wf0 = new WF0(this, interfaceC4174fU);
            }
        } else {
            wf0 = new WF0(this, interfaceC4174fU);
        }
        Object obj = wf0.X;
        XU xu = XU.O;
        int i8 = wf0.Z;
        if (i8 == 0) {
            Gg3.i(obj);
            AccessibilityNodeInfo accessibilityNodeInfoM = m();
            if (accessibilityNodeInfoM != null) {
                EnumC6257nF0 enumC6257nF2 = EnumC6257nF0.LEFT;
                EnumC6257nF0 enumC6257nF3 = EnumC6257nF0.RIGHT;
                int i9 = (enumC6257nF0 == enumC6257nF2 || enumC6257nF0 == enumC6257nF3) ? 1 : 4;
                int i10 = (enumC6257nF0 == enumC6257nF3 || enumC6257nF0 == EnumC6257nF0.DOWN) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 512;
                Bundle bundle = new Bundle();
                bundle.putInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT", i9);
                bundle.putBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN", false);
                int i11 = 0;
                for (int i12 = 0; i12 < i; i12++) {
                    try {
                        nu1 = Boolean.valueOf(accessibilityNodeInfoM.performAction(i10, bundle));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj2;
                    }
                    if (((Boolean) nu1).booleanValue()) {
                        i11++;
                    }
                }
                if (i11 <= 0) {
                    return new VF0(AbstractC6079mb1.e("cursor aur ", enumC6257nF0.O, " nahi ja sakta"), "nothing_to_do", false);
                }
                return new VF0(enumC6257nF0.O + " x" + i11 + " (cursor, " + p(accessibilityNodeInfoM, -1, 0) + ")", null, true);
            }
            if (Build.VERSION.SDK_INT >= 33) {
                switch (enumC6257nF0.ordinal()) {
                    case 10:
                        i2 = 16;
                        break;
                    case 11:
                        i2 = 17;
                        break;
                    case 12:
                        i2 = 18;
                        break;
                    default:
                        i2 = 19;
                        break;
                }
                c5725lG0 = this;
                i3 = i2;
                i4 = 0;
                i5 = i;
                enumC6257nF1 = enumC6257nF0;
                i6 = 0;
                if (i6 >= i5) {
                }
                if (i4 > 0) {
                    return new VF0(AbstractC0707Gu0.l(i4, enumC6257nF1.O, " key bheji x", " (asar screen pe dekh lo)"), null, true);
                }
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i6 = wf0.W;
            int i13 = wf0.V;
            i3 = wf0.U;
            int i14 = wf0.T;
            EnumC6257nF0 enumC6257nF4 = wf0.S;
            c5725lG0 = wf0.R;
            Gg3.i(obj);
            i5 = i14;
            i4 = i13;
            enumC6257nF1 = enumC6257nF4;
            i6++;
            if (i6 >= i5 && c5725lG0.a.performGlobalAction(i3)) {
                i4++;
                wf0.R = c5725lG0;
                wf0.S = enumC6257nF1;
                wf0.T = i5;
                wf0.U = i3;
                wf0.V = i4;
                wf0.W = i6;
                wf0.Z = 1;
                if (R03.b(80L, wf0) == xu) {
                    return xu;
                }
                i6++;
                if (i6 >= i5) {
                }
                if (i4 > 0) {
                    return new VF0(AbstractC0707Gu0.l(i4, enumC6257nF1.O, " key bheji x", " (asar screen pe dekh lo)"), null, true);
                }
            } else if (i4 > 0) {
                return new VF0(AbstractC0707Gu0.l(i4, enumC6257nF1.O, " key bheji x", " (asar screen pe dekh lo)"), null, true);
            }
        }
        return new VF0("field ke bahar arrow key is phone pe nahi chalti — list ke liye scroll_screen (amount=small) use karo", "blocked_by_os", false);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0130  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i, InterfaceC4174fU interfaceC4174fU) {
        XF0 xf0;
        C5911ly1 c5911ly1;
        String string;
        int i2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i3;
        C5725lG0 c5725lG0;
        if (interfaceC4174fU instanceof XF0) {
            xf0 = (XF0) interfaceC4174fU;
            int i4 = xf0.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                xf0.Y = i4 - Integer.MIN_VALUE;
            } else {
                xf0 = new XF0(this, interfaceC4174fU);
            }
        } else {
            xf0 = new XF0(this, interfaceC4174fU);
        }
        Object objC = xf0.W;
        XU xu = XU.O;
        int i5 = xf0.Y;
        if (i5 != 0) {
            if (i5 == 1) {
                Gg3.i(objC);
            }
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = xf0.V;
            i2 = xf0.U;
            string = xf0.T;
            accessibilityNodeInfo = xf0.S;
            c5725lG0 = xf0.R;
            Gg3.i(objC);
            if (((Boolean) objC).booleanValue() && !c5725lG0.a.I(accessibilityNodeInfo, string)) {
                return new VF0(AbstractC3708dj.j(p(accessibilityNodeInfo, -1, 0), " me backspace nahi hua"), "error", false);
            }
            if (i2 < string.length()) {
                c5725lG0.getClass();
                w(accessibilityNodeInfo, i2, i2);
            }
            return new VF0(AbstractC0094Ax.i("backspace (", q(c5725lG0, accessibilityNodeInfo), ", ", i3 - i2, " characters hataye)"), null, true);
        }
        Gg3.i(objC);
        AccessibilityNodeInfo accessibilityNodeInfoK = k();
        if (accessibilityNodeInfoK == null) {
            xf0.Y = 1;
            objC = c(i, xf0);
            return objC == xu ? xu : objC;
        }
        String strX = x(accessibilityNodeInfoK);
        if (strX.length() == 0) {
            return new VF0("field pehle se khaali hai", "nothing_to_do", false);
        }
        int iMin = Math.min(accessibilityNodeInfoK.getTextSelectionStart(), accessibilityNodeInfoK.getTextSelectionEnd());
        int iMax = Math.max(accessibilityNodeInfoK.getTextSelectionStart(), accessibilityNodeInfoK.getTextSelectionEnd());
        if (iMin >= 0 && iMax > iMin && iMax <= strX.length()) {
            c5911ly1 = new C5911ly1(new Integer(iMin), new Integer(iMax));
        } else if (1 > iMax || iMax > strX.length()) {
            int length = strX.length() - i;
            if (length < 0) {
                length = 0;
            }
            c5911ly1 = new C5911ly1(new Integer(length), new Integer(strX.length()));
        } else {
            int i6 = iMax - i;
            if (i6 < 0) {
                i6 = 0;
            }
            c5911ly1 = new C5911ly1(new Integer(i6), new Integer(iMax));
        }
        int iIntValue = ((Number) c5911ly1.O).intValue();
        int iIntValue2 = ((Number) c5911ly1.P).intValue();
        string = AbstractC5868ln2.Y(iIntValue, strX, iIntValue2).toString();
        xf0.R = this;
        xf0.S = accessibilityNodeInfoK;
        xf0.T = string;
        xf0.U = iIntValue;
        xf0.V = iIntValue2;
        xf0.Y = 2;
        Object objR = this.a.R(accessibilityNodeInfoK, string, xf0);
        if (objR == xu) {
            return xu;
        }
        i2 = iIntValue;
        accessibilityNodeInfo = accessibilityNodeInfoK;
        objC = objR;
        i3 = iIntValue2;
        c5725lG0 = this;
        if (((Boolean) objC).booleanValue()) {
        }
        if (i2 < string.length()) {
            c5725lG0.getClass();
            w(accessibilityNodeInfo, i2, i2);
        }
        return new VF0(AbstractC0094Ax.i("backspace (", q(c5725lG0, accessibilityNodeInfo), ", ", i3 - i2, " characters hataye)"), null, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(int i, InterfaceC4174fU interfaceC4174fU) {
        YF0 yf0;
        if (interfaceC4174fU instanceof YF0) {
            yf0 = (YF0) interfaceC4174fU;
            int i2 = yf0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yf0.U = i2 - Integer.MIN_VALUE;
            } else {
                yf0 = new YF0(this, interfaceC4174fU);
            }
        } else {
            yf0 = new YF0(this, interfaceC4174fU);
        }
        Object objB = yf0.S;
        Object obj = XU.O;
        int i3 = yf0.U;
        if (i3 == 0) {
            Gg3.i(objB);
            if (f() == null) {
                return r("backspace");
            }
            C0623Fz0 c0623Fz0S = this.a.s();
            yf0.R = i;
            yf0.U = 1;
            objB = c0623Fz0S.b(i, yf0);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = yf0.R;
            Gg3.i(objB);
        }
        C5911ly1 c5911ly1 = (C5911ly1) objB;
        Integer num = (Integer) c5911ly1.O;
        Integer num2 = (Integer) c5911ly1.P;
        if (num != null && num.intValue() == 0) {
            return new VF0("field pehle se khaali hai", "nothing_to_do", false);
        }
        if (num == null || num2 == null || num2.intValue() >= num.intValue()) {
            return (num == null || num2 == null) ? new VF0(AbstractC1329Mu.g("backspace x", i, " bheja (keyboard wala field padha nahi ja saka - screen pe dekh lo)"), null, true) : new VF0("keyboard wale field me backspace nahi hua", "error", false);
        }
        return new VF0(AbstractC1329Mu.g("backspace (keyboard wala field, ", num.intValue() - num2.intValue(), " characters hataye)"), null, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) {
        ZF0 zf0;
        if (interfaceC4174fU instanceof ZF0) {
            zf0 = (ZF0) interfaceC4174fU;
            int i = zf0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                zf0.T = i - Integer.MIN_VALUE;
            } else {
                zf0 = new ZF0(this, interfaceC4174fU);
            }
        } else {
            zf0 = new ZF0(this, interfaceC4174fU);
        }
        Object objC = zf0.R;
        XU xu = XU.O;
        int i2 = zf0.T;
        if (i2 == 0) {
            Gg3.i(objC);
            if (f() == null) {
                return r("clear");
            }
            C0623Fz0 c0623Fz0S = this.a.s();
            zf0.T = 1;
            objC = c0623Fz0S.c(zf0);
            if (objC == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objC);
        }
        Boolean bool = (Boolean) objC;
        if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
            return new VF0("clear (keyboard wala field)", null, true);
        }
        if (AbstractC2894ag3.b(bool, Boolean.FALSE)) {
            return new VF0("keyboard wala field khaali nahi hua", "error", false);
        }
        if (bool == null) {
            return new VF0("clear bheja (keyboard wala field padha nahi ja saka - screen pe dekh lo)", null, true);
        }
        throw new C6288nN();
    }

    public final VF0 e(int i, String str) {
        if (f() == null) {
            return r(str);
        }
        return this.a.s().d(i) ? new VF0(AbstractC3708dj.j(str, " bheja (keyboard wala field - asar screen pe dekh lo)"), null, true) : new VF0(AbstractC6079mb1.e("keyboard wale field me ", str, " nahi hua"), "error", false);
    }

    public final C0794Hq f() {
        InterfaceC9665zz0 interfaceC9665zz0H = this.a.s().h();
        C9129xz0 c9129xz0 = interfaceC9665zz0H instanceof C9129xz0 ? (C9129xz0) interfaceC9665zz0H : null;
        if (c9129xz0 != null) {
            return c9129xz0.a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU) {
        C2781aG0 c2781aG0;
        Integer numValueOf;
        if (interfaceC4174fU instanceof C2781aG0) {
            c2781aG0 = (C2781aG0) interfaceC4174fU;
            int i = c2781aG0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2781aG0.T = i - Integer.MIN_VALUE;
            } else {
                c2781aG0 = new C2781aG0(this, interfaceC4174fU);
            }
        } else {
            c2781aG0 = new C2781aG0(this, interfaceC4174fU);
        }
        Object objE = c2781aG0.R;
        XU xu = XU.O;
        int i2 = c2781aG0.T;
        if (i2 == 0) {
            Gg3.i(objE);
            C0794Hq c0794HqF = f();
            if (c0794HqF == null) {
                return r("enter");
            }
            C0623Fz0 c0623Fz0S = this.a.s();
            int i3 = c0794HqF.b;
            if ((1073741824 & i3) != 0) {
                numValueOf = null;
            } else {
                int i4 = i3 & 255;
                numValueOf = Integer.valueOf(i4);
                if (i4 != 2 && i4 != 3 && i4 != 4) {
                    numValueOf = null;
                }
            }
            c2781aG0.T = 1;
            objE = c0623Fz0S.e(numValueOf, c2781aG0);
            if (objE == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objE);
        }
        return AbstractC2894ag3.b((Boolean) objE, Boolean.TRUE) ? new VF0("enter (keyboard wala field; field khaali hua / aage badha)", null, true) : new VF0("enter key bheji (keyboard wala field) - asar screen pe dekh lo", null, true);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(InterfaceC4174fU interfaceC4174fU) {
        C3049bG0 c3049bG0;
        C5725lG0 c5725lG0;
        String string;
        C5725lG0 c5725lG1;
        Object objF;
        String str;
        CharSequence charSequence;
        String string2;
        if (interfaceC4174fU instanceof C3049bG0) {
            c3049bG0 = (C3049bG0) interfaceC4174fU;
            int i = c3049bG0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3049bG0.V = i - Integer.MIN_VALUE;
            } else {
                c3049bG0 = new C3049bG0(this, interfaceC4174fU);
            }
        } else {
            c3049bG0 = new C3049bG0(this, interfaceC4174fU);
        }
        Object objF2 = c3049bG0.T;
        XU xu = XU.O;
        int i2 = c3049bG0.V;
        if (i2 != 0) {
            if (i2 == 1) {
                c5725lG0 = (C5725lG0) c3049bG0.R;
                Gg3.i(objF2);
            } else if (i2 == 2) {
                String str2 = c3049bG0.S;
                c5725lG1 = (C5725lG0) c3049bG0.R;
                Gg3.i(objF2);
                string = str2;
                C0623Fz0 c0623Fz0S = c5725lG1.a.s();
                c3049bG0.R = string;
                c3049bG0.S = null;
                c3049bG0.V = 3;
                objF = c0623Fz0S.f(c3049bG0);
                if (objF == xu) {
                    return xu;
                }
                str = string;
                objF2 = objF;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c3049bG0.R;
                Gg3.i(objF2);
            }
            charSequence = (CharSequence) objF2;
            if (charSequence != null) {
                string2 = charSequence.toString();
            } else {
                string2 = null;
            }
            if (str != null || string2 == null) {
                return new VF0("paste bheja (keyboard wala field padha nahi ja saka - screen pe dekh lo)", null, true);
            }
            return !string2.equals(str) ? new VF0("paste (keyboard wala field)", null, true) : new VF0("paste nahi hua - clipboard khaali ho sakta hai (write_clipboard se pehle text daalo)", "nothing_to_do", false);
        }
        Gg3.i(objF2);
        C0794Hq c0794HqF = f();
        if (c0794HqF == null) {
            return r("paste");
        }
        InterfaceC1002Jq interfaceC1002JqR = C7191qj1.r(c0794HqF);
        if (!interfaceC1002JqR.equals(C1799Rh1.Q)) {
            return new VF0(C7191qj1.L(interfaceC1002JqR), "blocked_by_policy", false);
        }
        C0623Fz0 c0623Fz0S2 = this.a.s();
        c3049bG0.R = this;
        c3049bG0.V = 1;
        objF2 = c0623Fz0S2.f(c3049bG0);
        if (objF2 == xu) {
            return xu;
        }
        c5725lG0 = this;
        CharSequence charSequence2 = (CharSequence) objF2;
        string = charSequence2 != null ? charSequence2.toString() : null;
        if (!c5725lG0.a.s().d(R.id.paste)) {
            return new VF0("keyboard wale field me paste nahi hua", "error", false);
        }
        c3049bG0.R = c5725lG0;
        c3049bG0.S = string;
        c3049bG0.V = 2;
        if (R03.b(150L, c3049bG0) == xu) {
            return xu;
        }
        c5725lG1 = c5725lG0;
        C0623Fz0 c0623Fz0S3 = c5725lG1.a.s();
        c3049bG0.R = string;
        c3049bG0.S = null;
        c3049bG0.V = 3;
        objF = c0623Fz0S3.f(c3049bG0);
        if (objF == xu) {
            return xu;
        }
        str = string;
        objF2 = objF;
        charSequence = (CharSequence) objF2;
        if (charSequence != null) {
            string2 = charSequence.toString();
        } else {
            string2 = null;
        }
        if (str != null) {
        }
        return new VF0("paste bheja (keyboard wala field padha nahi ja saka - screen pe dekh lo)", null, true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(InterfaceC4174fU interfaceC4174fU) {
        C3316cG0 c3316cG0;
        AccessibilityNodeInfo accessibilityNodeInfoK;
        C5725lG0 c5725lG0;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C5725lG0 c5725lG1;
        if (interfaceC4174fU instanceof C3316cG0) {
            c3316cG0 = (C3316cG0) interfaceC4174fU;
            int i = c3316cG0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3316cG0.V = i - Integer.MIN_VALUE;
            } else {
                c3316cG0 = new C3316cG0(this, interfaceC4174fU);
            }
        } else {
            c3316cG0 = new C3316cG0(this, interfaceC4174fU);
        }
        Object objD = c3316cG0.T;
        XU xu = XU.O;
        int i2 = c3316cG0.V;
        if (i2 == 0) {
            Gg3.i(objD);
            accessibilityNodeInfoK = k();
            if (accessibilityNodeInfoK == null) {
                c3316cG0.V = 1;
                objD = d(c3316cG0);
                return objD == xu ? xu : objD;
            }
            if (x(accessibilityNodeInfoK).length() == 0) {
                return new VF0(AbstractC6079mb1.e("clear (", p(accessibilityNodeInfoK, -1, 0), " pehle se khaali tha)"), null, true);
            }
            c3316cG0.R = this;
            c3316cG0.S = accessibilityNodeInfoK;
            c3316cG0.V = 2;
            if (this.a.R(accessibilityNodeInfoK, "", c3316cG0) == xu) {
                return xu;
            }
            c5725lG0 = this;
            c3316cG0.R = c5725lG0;
            c3316cG0.S = accessibilityNodeInfoK;
            c3316cG0.V = 3;
            if (R03.b(150L, c3316cG0) == xu) {
                return xu;
            }
            accessibilityNodeInfo = accessibilityNodeInfoK;
            c5725lG1 = c5725lG0;
        } else {
            if (i2 == 1) {
                Gg3.i(objD);
            }
            if (i2 == 2) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = c3316cG0.S;
                c5725lG0 = c3316cG0.R;
                Gg3.i(objD);
                accessibilityNodeInfoK = accessibilityNodeInfo2;
                c3316cG0.R = c5725lG0;
                c3316cG0.S = accessibilityNodeInfoK;
                c3316cG0.V = 3;
                if (R03.b(150L, c3316cG0) == xu) {
                    return xu;
                }
                accessibilityNodeInfo = accessibilityNodeInfoK;
                c5725lG1 = c5725lG0;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                accessibilityNodeInfo = c3316cG0.S;
                c5725lG1 = c3316cG0.R;
                Gg3.i(objD);
            }
        }
        c5725lG1.getClass();
        return x(accessibilityNodeInfo).length() == 0 ? new VF0(AbstractC6079mb1.e("clear (", p(accessibilityNodeInfo, -1, 0), ")"), null, true) : new VF0(AbstractC3708dj.j(p(accessibilityNodeInfo, -1, 0), " khaali nahi hua"), "error", false);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:58:0x0132  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(int i, InterfaceC4174fU interfaceC4174fU, String str) {
        C3584dG0 c3584dG0;
        AccessibilityNodeInfo accessibilityNodeInfoK;
        C5725lG0 c5725lG0;
        String str2;
        String str3;
        int length;
        Object nu1;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i2;
        String str4;
        C5725lG0 c5725lG1;
        if (interfaceC4174fU instanceof C3584dG0) {
            c3584dG0 = (C3584dG0) interfaceC4174fU;
            int i3 = c3584dG0.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3584dG0.Y = i3 - Integer.MIN_VALUE;
            } else {
                c3584dG0 = new C3584dG0(this, interfaceC4174fU);
            }
        } else {
            c3584dG0 = new C3584dG0(this, interfaceC4174fU);
        }
        Object obj = c3584dG0.W;
        XU xu = XU.O;
        int i4 = c3584dG0.Y;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    i = c3584dG0.V;
                    str3 = c3584dG0.U;
                    AccessibilityNodeInfo accessibilityNodeInfo2 = c3584dG0.T;
                    str2 = c3584dG0.S;
                    c5725lG0 = c3584dG0.R;
                    Gg3.i(obj);
                    accessibilityNodeInfoK = accessibilityNodeInfo2;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c3584dG0.V;
                    str3 = c3584dG0.U;
                    accessibilityNodeInfo = c3584dG0.T;
                    str4 = c3584dG0.S;
                    c5725lG1 = c3584dG0.R;
                    Gg3.i(obj);
                }
                c5725lG1.getClass();
                if (x(accessibilityNodeInfo).length() >= str3.length()) {
                    return new VF0("cut nahi hua — text field me waise hi hai", "error", false);
                }
                c5725lG0 = c5725lG1;
                accessibilityNodeInfoK = accessibilityNodeInfo;
                str2 = str4;
                length = i2;
                return new VF0(str2 + " (" + q(c5725lG0, accessibilityNodeInfoK) + ", " + length + " characters)", null, true);
            }
            Gg3.i(obj);
            accessibilityNodeInfoK = k();
            if (accessibilityNodeInfoK == null) {
                return e(i == 65536 ? R.id.cut : R.id.copy, str);
            }
            String strX = x(accessibilityNodeInfoK);
            if (strX.length() == 0) {
                return new VF0(AbstractC6079mb1.e("field khaali hai, ", str, " karne ko kuch nahi"), "nothing_to_do", false);
            }
            c3584dG0.R = this;
            c3584dG0.S = str;
            c3584dG0.T = accessibilityNodeInfoK;
            c3584dG0.U = strX;
            c3584dG0.V = i;
            c3584dG0.Y = 1;
            if (l(accessibilityNodeInfoK, c3584dG0) == xu) {
                return xu;
            }
            c5725lG0 = this;
            str2 = str;
            str3 = strX;
            nu1 = Boolean.valueOf(accessibilityNodeInfoK.performAction(i));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        int iMin = Math.min(accessibilityNodeInfoK.getTextSelectionStart(), accessibilityNodeInfoK.getTextSelectionEnd());
        int iMax = Math.max(accessibilityNodeInfoK.getTextSelectionStart(), accessibilityNodeInfoK.getTextSelectionEnd());
        if (iMin < 0 || iMax <= iMin || iMax > str3.length()) {
            int length2 = str3.length();
            c5725lG0.getClass();
            w(accessibilityNodeInfoK, 0, length2);
            length = str3.length();
        } else {
            length = iMax - iMin;
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (!((Boolean) nu1).booleanValue()) {
            return new VF0(AbstractC7055qD2.k(q(c5725lG0, accessibilityNodeInfoK), " ne ", str2, " nahi hone diya (password field me copy band hota hai)"), "blocked_by_os", false);
        }
        if (i == 65536) {
            c3584dG0.R = c5725lG0;
            c3584dG0.S = str2;
            c3584dG0.T = accessibilityNodeInfoK;
            c3584dG0.U = str3;
            c3584dG0.V = length;
            c3584dG0.Y = 2;
            if (R03.b(150L, c3584dG0) == xu) {
                return xu;
            }
            accessibilityNodeInfo = accessibilityNodeInfoK;
            i2 = length;
            str4 = str2;
            c5725lG1 = c5725lG0;
            c5725lG1.getClass();
            if (x(accessibilityNodeInfo).length() >= str3.length()) {
                return new VF0("cut nahi hua — text field me waise hi hai", "error", false);
            }
            c5725lG0 = c5725lG1;
            accessibilityNodeInfoK = accessibilityNodeInfo;
            str2 = str4;
            length = i2;
        }
        return new VF0(str2 + " (" + q(c5725lG0, accessibilityNodeInfoK) + ", " + length + " characters)", null, true);
    }

    public final AccessibilityNodeInfo k() {
        AccessibilityNodeInfo accessibilityNodeInfoM = m();
        if (accessibilityNodeInfoM != null) {
            return accessibilityNodeInfoM;
        }
        C0283Cs0 c0283Cs0 = C0283Cs0.i0;
        MayaAccessibilityService mayaAccessibilityService = this.a;
        ArrayList arrayListI = mayaAccessibilityService.i(c0283Cs0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListI) {
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj)) {
                arrayList.add(obj);
            }
        }
        return (AccessibilityNodeInfo) AbstractC6552oM.i0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(AccessibilityNodeInfo accessibilityNodeInfo, InterfaceC4174fU interfaceC4174fU) {
        C3851eG0 c3851eG0;
        C5725lG0 c5725lG0;
        C5725lG0 c5725lG1;
        if (interfaceC4174fU instanceof C3851eG0) {
            c3851eG0 = (C3851eG0) interfaceC4174fU;
            int i = c3851eG0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3851eG0.V = i - Integer.MIN_VALUE;
            } else {
                c3851eG0 = new C3851eG0(this, interfaceC4174fU);
            }
        } else {
            c3851eG0 = new C3851eG0(this, interfaceC4174fU);
        }
        Object obj = c3851eG0.T;
        XU xu = XU.O;
        int i2 = c3851eG0.V;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    accessibilityNodeInfo = c3851eG0.S;
                    c5725lG0 = c3851eG0.R;
                    Gg3.i(obj);
                } else if (i2 == 2) {
                    accessibilityNodeInfo = c3851eG0.S;
                    c5725lG0 = c3851eG0.R;
                    Gg3.i(obj);
                    if (c5725lG0.n(accessibilityNodeInfo)) {
                        return Boolean.TRUE;
                    }
                    try {
                        accessibilityNodeInfo.performAction(16);
                    } catch (Throwable unused) {
                    }
                    c3851eG0.R = c5725lG0;
                    c3851eG0.S = accessibilityNodeInfo;
                    c3851eG0.V = 3;
                    if (R03.b(150L, c3851eG0) == xu) {
                        return xu;
                    }
                    c5725lG1 = c5725lG0;
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    accessibilityNodeInfo = c3851eG0.S;
                    c5725lG1 = c3851eG0.R;
                    Gg3.i(obj);
                }
                return Boolean.valueOf(c5725lG1.n(accessibilityNodeInfo));
            }
            Gg3.i(obj);
            if (n(accessibilityNodeInfo)) {
                return Boolean.TRUE;
            }
            if (!this.a.y(accessibilityNodeInfo)) {
                try {
                    accessibilityNodeInfo.performAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN.getId());
                } catch (Throwable unused2) {
                }
                c3851eG0.R = this;
                c3851eG0.S = accessibilityNodeInfo;
                c3851eG0.V = 1;
                if (R03.b(150L, c3851eG0) == xu) {
                    return xu;
                }
            }
            c5725lG0 = this;
            accessibilityNodeInfo.performAction(1);
        } catch (Throwable unused3) {
        }
        c3851eG0.R = c5725lG0;
        c3851eG0.S = accessibilityNodeInfo;
        c3851eG0.V = 2;
        if (R03.b(150L, c3851eG0) == xu) {
            return xu;
        }
        if (c5725lG0.n(accessibilityNodeInfo)) {
            return Boolean.TRUE;
        }
        accessibilityNodeInfo.performAction(16);
        c3851eG0.R = c5725lG0;
        c3851eG0.S = accessibilityNodeInfo;
        c3851eG0.V = 3;
        if (R03.b(150L, c3851eG0) == xu) {
            return xu;
        }
        c5725lG1 = c5725lG0;
        return Boolean.valueOf(c5725lG1.n(accessibilityNodeInfo));
    }

    public final AccessibilityNodeInfo m() {
        Object nu1;
        try {
            AccessibilityNodeInfo rootInActiveWindow = this.a.getRootInActiveWindow();
            nu1 = rootInActiveWindow != null ? rootInActiveWindow.findFocus(1) : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) nu1;
        if (accessibilityNodeInfo == null || !accessibilityNodeInfo.isEditable()) {
            return null;
        }
        return accessibilityNodeInfo;
    }

    public final boolean n(AccessibilityNodeInfo accessibilityNodeInfo) {
        Object nu1;
        try {
            accessibilityNodeInfo.refresh();
            nu1 = Boolean.valueOf(accessibilityNodeInfo.isFocused());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue() || AbstractC2894ag3.b(m(), accessibilityNodeInfo);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object o(int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        C4119fG0 c4119fG0;
        int i3;
        String strP;
        String str;
        if (interfaceC4174fU instanceof C4119fG0) {
            c4119fG0 = (C4119fG0) interfaceC4174fU;
            int i4 = c4119fG0.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4119fG0.V = i4 - Integer.MIN_VALUE;
            } else {
                c4119fG0 = new C4119fG0(this, interfaceC4174fU);
            }
        } else {
            c4119fG0 = new C4119fG0(this, interfaceC4174fU);
        }
        Object objL = c4119fG0.T;
        Object obj = XU.O;
        int i5 = c4119fG0.V;
        if (i5 == 0) {
            Gg3.i(objL);
            ArrayList<AccessibilityNodeInfo> arrayListI = this.a.i(C0283Cs0.j0);
            ArrayList arrayList = new ArrayList();
            for (AccessibilityNodeInfo accessibilityNodeInfo : arrayListI) {
                C9632zr c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo);
                C5911ly1 c5911ly1 = c9632zrE != null ? new C5911ly1(accessibilityNodeInfo, c9632zrE) : null;
                if (c5911ly1 != null) {
                    arrayList.add(c5911ly1);
                }
            }
            List listK0 = AbstractC6552oM.k0(arrayList, B52.b(C0283Cs0.k0, C0283Cs0.l0));
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listK0, 10));
            Iterator it = listK0.iterator();
            while (it.hasNext()) {
                arrayList2.add((AccessibilityNodeInfo) ((C5911ly1) it.next()).O);
            }
            if (arrayList2.isEmpty()) {
                return new VF0("screen pe koi text field nahi hai", "not_found", false);
            }
            AccessibilityNodeInfo accessibilityNodeInfoM = m();
            int size = -1;
            if (accessibilityNodeInfoM == null) {
                i3 = -1;
                break;
            }
            Iterator it2 = arrayList2.iterator();
            i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (AbstractC2894ag3.b((AccessibilityNodeInfo) it2.next(), accessibilityNodeInfoM)) {
                    break;
                }
                i3++;
            }
            if (i3 >= 0) {
                size = i3;
            } else if (i <= 0) {
                size = arrayList2.size();
            }
            int i6 = (i2 * i) + size;
            if (i6 < 0 || i6 >= arrayList2.size()) {
                return new VF0(i > 0 ? "aage koi text field nahi (ye aakhri field hai)" : "peeche koi text field nahi (ye pehla field hai)", "nothing_to_do", false);
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayList2.get(i6);
            strP = p(accessibilityNodeInfo2, i6, arrayList2.size());
            str = i > 0 ? "tab" : "shift+tab";
            c4119fG0.R = strP;
            c4119fG0.S = str;
            c4119fG0.V = 1;
            objL = l(accessibilityNodeInfo2, c4119fG0);
            if (objL == obj) {
                return obj;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c4119fG0.S;
            strP = c4119fG0.R;
            Gg3.i(objL);
        }
        return ((Boolean) objL).booleanValue() ? new VF0(NK.g(str, " -> ", strP), null, true) : new VF0(AbstractC3708dj.j(strP, " pe focus nahi gaya — us field pe seedha tap karo"), "error", false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0060 -> B:12:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object s(int r11, defpackage.InterfaceC4174fU r12, boolean r13) {
        /*
            r10 = this;
            r0 = 1
            boolean r1 = r12 instanceof defpackage.C4387gG0
            if (r1 == 0) goto L14
            r1 = r12
            gG0 r1 = (defpackage.C4387gG0) r1
            int r2 = r1.Y
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L14
            int r2 = r2 - r3
            r1.Y = r2
            goto L19
        L14:
            gG0 r1 = new gG0
            r1.<init>(r10, r12)
        L19:
            java.lang.Object r12 = r1.W
            XU r2 = defpackage.XU.O
            int r3 = r1.Y
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L3f
            if (r3 != r0) goto L37
            int r11 = r1.V
            int r13 = r1.U
            int r3 = r1.T
            boolean r6 = r1.S
            lG0 r7 = r1.R
            defpackage.Gg3.i(r12)
            r9 = r1
            r1 = r13
            r13 = r6
        L35:
            r6 = r9
            goto L64
        L37:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3f:
            defpackage.Gg3.i(r12)
            r7 = r10
            r12 = r11
            r3 = r1
            r11 = r5
            r1 = r11
        L47:
            if (r11 >= r12) goto L6f
            com.getmaya.android.automation.MayaAccessibilityService r6 = r7.a
            r3.R = r7
            r3.S = r13
            r3.T = r12
            r3.U = r1
            r3.V = r11
            r3.Y = r0
            com.getmaya.android.automation.MayaAccessibilityService r8 = com.getmaya.android.automation.MayaAccessibilityService.V
            java.lang.Object r6 = r6.O(r13, r5, r4, r3)
            if (r6 != r2) goto L60
            return r2
        L60:
            r9 = r3
            r3 = r12
            r12 = r6
            goto L35
        L64:
            wY0 r12 = (defpackage.C8744wY0) r12
            int r12 = r12.a
            if (r12 != r0) goto L6f
            int r1 = r1 + r0
            int r11 = r11 + r0
            r12 = r3
            r3 = r6
            goto L47
        L6f:
            if (r13 == 0) goto L74
            java.lang.String r11 = "page down"
            goto L76
        L74:
            java.lang.String r11 = "page up"
        L76:
            if (r1 <= 0) goto L84
            VF0 r12 = new VF0
            java.lang.String r13 = " x"
            java.lang.String r11 = defpackage.AbstractC6494o8.k(r11, r1, r13)
            r12.<init>(r11, r4, r0)
            goto L9b
        L84:
            VF0 r12 = new VF0
            if (r13 == 0) goto L8b
            java.lang.String r13 = "end"
            goto L8e
        L8b:
            java.lang.String r13 = "upar"
        L8e:
            java.lang.String r0 = " nahi hua — list pehle se "
            java.lang.String r1 = " pe hai"
            java.lang.String r11 = defpackage.AbstractC7055qD2.k(r11, r0, r13, r1)
            java.lang.String r13 = "nothing_to_do"
            r12.<init>(r11, r13, r5)
        L9b:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5725lG0.s(int, fU, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:73:0x010a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0123 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(InterfaceC4174fU interfaceC4174fU) {
        C4655hG0 c4655hG0;
        AccessibilityNodeInfo accessibilityNodeInfoK;
        Object nu1;
        Object nu2;
        String strX;
        C5725lG0 c5725lG0;
        CharSequence text;
        Object nu3;
        Object obj;
        boolean zBooleanValue;
        AccessibilityNodeInfo accessibilityNodeInfo;
        boolean z;
        C5725lG0 c5725lG1;
        if (interfaceC4174fU instanceof C4655hG0) {
            c4655hG0 = (C4655hG0) interfaceC4174fU;
            int i = c4655hG0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4655hG0.X = i - Integer.MIN_VALUE;
            } else {
                c4655hG0 = new C4655hG0(this, interfaceC4174fU);
            }
        } else {
            c4655hG0 = new C4655hG0(this, interfaceC4174fU);
        }
        Object objH = c4655hG0.V;
        XU xu = XU.O;
        int i2 = c4655hG0.X;
        if (i2 == 0) {
            Gg3.i(objH);
            accessibilityNodeInfoK = k();
            if (accessibilityNodeInfoK == null) {
                c4655hG0.X = 1;
                objH = h(c4655hG0);
                return objH == xu ? xu : objH;
            }
            List list = C5037ih0.a;
            try {
                CharSequence hintText = accessibilityNodeInfoK.getHintText();
                nu1 = hintText != null ? hintText.toString() : null;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            String str = (String) nu1;
            try {
                AccessibilityNodeInfo labeledBy = accessibilityNodeInfoK.getLabeledBy();
                nu2 = (labeledBy == null || (text = labeledBy.getText()) == null) ? null : text.toString();
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            String str2 = (String) nu2;
            String viewIdResourceName = accessibilityNodeInfoK.getViewIdResourceName();
            String strJ0 = viewIdResourceName != null ? AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName) : null;
            CharSequence contentDescription = accessibilityNodeInfoK.getContentDescription();
            EnumC4770hh0 enumC4770hh0C = C5037ih0.c(str, str2, strJ0, contentDescription != null ? contentDescription.toString() : null);
            if (enumC4770hh0C != null) {
                return new VF0(NK.h(new StringBuilder("ye "), enumC4770hh0C.O, " wala field hai — isme main nahi daalti, user khud bhare"), "blocked_by_policy", false);
            }
            strX = x(accessibilityNodeInfoK);
            c4655hG0.R = this;
            c4655hG0.S = accessibilityNodeInfoK;
            c4655hG0.T = strX;
            c4655hG0.X = 2;
            if (l(accessibilityNodeInfoK, c4655hG0) == xu) {
                return xu;
            }
            c5725lG0 = this;
            nu3 = Boolean.valueOf(accessibilityNodeInfoK.performAction(32768));
            obj = Boolean.FALSE;
            if (nu3 instanceof NU1) {
                nu3 = obj;
            }
            zBooleanValue = ((Boolean) nu3).booleanValue();
            c4655hG0.R = c5725lG0;
            c4655hG0.S = accessibilityNodeInfoK;
            c4655hG0.T = strX;
            c4655hG0.U = zBooleanValue;
            c4655hG0.X = 3;
            if (R03.b(150L, c4655hG0) == xu) {
                return xu;
            }
            accessibilityNodeInfo = accessibilityNodeInfoK;
            z = zBooleanValue;
            c5725lG1 = c5725lG0;
        } else {
            if (i2 == 1) {
                Gg3.i(objH);
            }
            if (i2 == 2) {
                strX = c4655hG0.T;
                AccessibilityNodeInfo accessibilityNodeInfo2 = c4655hG0.S;
                c5725lG0 = c4655hG0.R;
                Gg3.i(objH);
                accessibilityNodeInfoK = accessibilityNodeInfo2;
                try {
                    nu3 = Boolean.valueOf(accessibilityNodeInfoK.performAction(32768));
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                obj = Boolean.FALSE;
                if (nu3 instanceof NU1) {
                    nu3 = obj;
                }
                zBooleanValue = ((Boolean) nu3).booleanValue();
                c4655hG0.R = c5725lG0;
                c4655hG0.S = accessibilityNodeInfoK;
                c4655hG0.T = strX;
                c4655hG0.U = zBooleanValue;
                c4655hG0.X = 3;
                if (R03.b(150L, c4655hG0) == xu) {
                    return xu;
                }
                accessibilityNodeInfo = accessibilityNodeInfoK;
                z = zBooleanValue;
                c5725lG1 = c5725lG0;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = c4655hG0.U;
                strX = c4655hG0.T;
                accessibilityNodeInfo = c4655hG0.S;
                c5725lG1 = c4655hG0.R;
                Gg3.i(objH);
            }
        }
        if (z) {
            c5725lG1.getClass();
            if (!x(accessibilityNodeInfo).equals(strX)) {
                return new VF0(AbstractC6079mb1.e("paste (", p(accessibilityNodeInfo, -1, 0), ")"), null, true);
            }
        }
        return new VF0("paste nahi hua — clipboard khaali ho sakta hai (write_clipboard se pehle text daalo)", "nothing_to_do", false);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x006e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0071 -> B:30:0x0086). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0083 -> B:30:0x0086). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object u(int r10, defpackage.InterfaceC0139Bi0 r11, defpackage.InterfaceC4174fU r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.C5189jG0
            if (r0 == 0) goto L13
            r0 = r12
            jG0 r0 = (defpackage.C5189jG0) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            jG0 r0 = new jG0
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.V
            XU r1 = defpackage.XU.O
            int r2 = r0.X
            r3 = 0
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3b
            if (r2 != r5) goto L33
            int r10 = r0.S
            int r11 = r0.R
            VF0 r2 = r0.U
            Bi0 r6 = r0.T
            defpackage.Gg3.i(r12)
            goto L86
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            int r10 = r0.S
            int r11 = r0.R
            Bi0 r2 = r0.T
            defpackage.Gg3.i(r12)
            r6 = r2
            goto L67
        L46:
            defpackage.Gg3.i(r12)
            VF0 r12 = new VF0
            r2 = 0
            java.lang.String r6 = ""
            r12.<init>(r6, r3, r2)
        L51:
            if (r2 >= r10) goto L8c
            r0.T = r11
            r0.U = r3
            r0.R = r10
            r0.S = r2
            r0.X = r4
            java.lang.Object r12 = r11.k(r0)
            if (r12 != r1) goto L64
            return r1
        L64:
            r6 = r11
            r11 = r10
            r10 = r2
        L67:
            r2 = r12
            VF0 r2 = (defpackage.VF0) r2
            boolean r12 = r2.a
            if (r12 != 0) goto L6f
            return r2
        L6f:
            int r12 = r11 + (-1)
            if (r10 >= r12) goto L86
            r0.T = r6
            r0.U = r2
            r0.R = r11
            r0.S = r10
            r0.X = r5
            r7 = 80
            java.lang.Object r12 = defpackage.R03.b(r7, r0)
            if (r12 != r1) goto L86
            return r1
        L86:
            r12 = r2
            int r2 = r10 + 1
            r10 = r11
            r11 = r6
            goto L51
        L8c:
            if (r10 <= r4) goto La0
            java.lang.String r11 = r12.b
            java.lang.String r0 = " x"
            java.lang.String r10 = defpackage.AbstractC6494o8.k(r11, r10, r0)
            VF0 r11 = new VF0
            boolean r0 = r12.a
            java.lang.String r12 = r12.c
            r11.<init>(r10, r12, r0)
            r12 = r11
        La0:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5725lG0.u(int, Bi0, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(InterfaceC4174fU interfaceC4174fU) {
        C5457kG0 c5457kG0;
        AccessibilityNodeInfo accessibilityNodeInfoK;
        C5725lG0 c5725lG0;
        int i;
        if (interfaceC4174fU instanceof C5457kG0) {
            c5457kG0 = (C5457kG0) interfaceC4174fU;
            int i2 = c5457kG0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5457kG0.W = i2 - Integer.MIN_VALUE;
            } else {
                c5457kG0 = new C5457kG0(this, interfaceC4174fU);
            }
        } else {
            c5457kG0 = new C5457kG0(this, interfaceC4174fU);
        }
        Object obj = c5457kG0.U;
        XU xu = XU.O;
        int i3 = c5457kG0.W;
        if (i3 == 0) {
            Gg3.i(obj);
            accessibilityNodeInfoK = k();
            if (accessibilityNodeInfoK == null) {
                return e(R.id.selectAll, "select all");
            }
            int length = x(accessibilityNodeInfoK).length();
            if (length == 0) {
                return new VF0("field khaali hai, select karne ko kuch nahi", "nothing_to_do", false);
            }
            c5457kG0.R = this;
            c5457kG0.S = accessibilityNodeInfoK;
            c5457kG0.T = length;
            c5457kG0.W = 1;
            if (l(accessibilityNodeInfoK, c5457kG0) == xu) {
                return xu;
            }
            c5725lG0 = this;
            i = length;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c5457kG0.T;
            accessibilityNodeInfoK = c5457kG0.S;
            c5725lG0 = c5457kG0.R;
            Gg3.i(obj);
        }
        c5725lG0.getClass();
        return w(accessibilityNodeInfoK, 0, i) ? new VF0(AbstractC0094Ax.i("select all (", p(accessibilityNodeInfoK, -1, 0), ", ", i, " characters)"), null, true) : new VF0(AbstractC3708dj.j(p(accessibilityNodeInfoK, -1, 0), " me select nahi hua"), "error", false);
    }
}
