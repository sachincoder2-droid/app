package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: fv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4291fv {
    public static final C4291fv a = new C4291fv();
    public static final List b = AbstractC6820pM.i("End call", "End", "Hang up", "कॉल समाप्त", "काटें");
    public static final List c = AbstractC6820pM.i("Decline", "Reject", "Dismiss", "अस्वीकार", "काटें");

    public static int b(Context context) {
        Object nu1;
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager == null) {
            return -1;
        }
        try {
            nu1 = Integer.valueOf(audioManager.getMode());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1;
        }
        return ((Number) nu1).intValue();
    }

    public static boolean c(Context context) {
        Object nu1;
        Object nu2;
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager == null) {
            return true;
        }
        try {
            nu1 = Integer.valueOf(audioManager.getMode());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1;
        }
        int iIntValue = ((Number) nu1).intValue();
        try {
            nu2 = Boolean.valueOf(MayaForegroundService.i6.O.getValue() != EnumC5004ia1.O);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj = Boolean.FALSE;
        if (nu2 instanceof NU1) {
            nu2 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu2).booleanValue();
        Integer numF = f(context);
        if (numF != null) {
            if (numF.intValue() != 0) {
                return true;
            }
        } else if (iIntValue != 0 && (iIntValue == 1 || iIntValue == 2 || iIntValue != 3 || !zBooleanValue)) {
            return true;
        }
        return false;
    }

    public static C3488cv d(Context context, boolean z) {
        C3488cv c3488cv;
        if (AbstractC4986iW.d(context, "android.permission.ANSWER_PHONE_CALLS") != 0) {
            return new C3488cv("Phone call permission (Answer phone calls) is OFF — enable it from the app's Permissions screen first.", "needs_permission", false);
        }
        Object systemService = context.getSystemService("telecom");
        TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
        if (telecomManager == null) {
            return new C3488cv("Telecom service unavailable on this device.", "blocked_by_os", false);
        }
        if (Build.VERSION.SDK_INT < 28) {
            return new C3488cv("Ending calls programmatically needs Android 9 or newer.", "blocked_by_os", false);
        }
        if (!c(context)) {
            return new C3488cv(z ? "Koi call aa hi nahi rahi thi." : "Abhi koi call chal hi nahi rahi.", "nothing_to_do", false);
        }
        try {
            if (telecomManager.endCall()) {
                c3488cv = new C3488cv(z ? "Call rejected." : "Call ended.", null, true);
            } else {
                c3488cv = new C3488cv("Phone ne call kaatne nahi di — is ROM pe Maya ko ye permission nahi hai.", "blocked_by_os", false);
            }
            return c3488cv;
        } catch (Exception e) {
            return new C3488cv(AbstractC1329Mu.h("Could not end the call: ", e.getMessage()), "error", false);
        }
    }

    public static Integer f(Context context) {
        Object nu1;
        if (AbstractC4986iW.d(context, "android.permission.READ_PHONE_STATE") != 0) {
            return null;
        }
        Object systemService = context.getSystemService("phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null) {
            return null;
        }
        try {
            nu1 = Integer.valueOf(telephonyManager.getCallState());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (Integer) (nu1 instanceof NU1 ? null : nu1);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, EnumC0714Gw enumC0714Gw, InterfaceC4174fU interfaceC4174fU) {
        C3755dv c3755dv;
        EnumC6705ow enumC6705ow;
        C4291fv c4291fv;
        Boolean boolValueOf;
        if (interfaceC4174fU instanceof C3755dv) {
            c3755dv = (C3755dv) interfaceC4174fU;
            int i = c3755dv.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3755dv.X = i - Integer.MIN_VALUE;
            } else {
                c3755dv = new C3755dv(this, interfaceC4174fU);
            }
        } else {
            c3755dv = new C3755dv(this, interfaceC4174fU);
        }
        Object obj = c3755dv.V;
        XU xu = XU.O;
        int i2 = c3755dv.X;
        EnumC6705ow enumC6705ow2 = EnumC6705ow.O;
        if (i2 == 0) {
            Gg3.i(obj);
            if (AbstractC4986iW.d(context, "android.permission.ANSWER_PHONE_CALLS") != 0) {
                return new C3488cv("Phone call permission (Answer phone calls) is OFF — enable it from the app's Permissions screen first.", "needs_permission", false);
            }
            Object systemService = context.getSystemService("telecom");
            TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
            if (telecomManager == null) {
                return new C3488cv("Telecom service unavailable on this device.", "blocked_by_os", false);
            }
            Integer numF = f(context);
            int iB = b(context);
            EnumC6705ow enumC6705ow3 = EnumC6705ow.P;
            if (numF != null) {
                if (numF.intValue() == 1) {
                    enumC6705ow = enumC6705ow2;
                } else {
                    enumC6705ow = enumC6705ow3;
                }
            } else if (iB == 0) {
                enumC6705ow = enumC6705ow3;
            } else if (iB != 1) {
                enumC6705ow = EnumC6705ow.Q;
            } else {
                enumC6705ow = enumC6705ow2;
            }
            if (enumC6705ow == enumC6705ow3) {
                return new C3488cv("Abhi koi call ring nahi ho rahi — kuch uthaya nahi. Chup mat ho jao, normal baat jaari rakho. (Agar user ne call ke baare me kuch nahi bola tha to ye tool galti se chala — us par kuch mat bolo.)", "nothing_to_do", false);
            }
            try {
                telecomManager.acceptRingingCall();
                c3755dv.R = this;
                c3755dv.S = context;
                c3755dv.T = enumC0714Gw;
                c3755dv.U = enumC6705ow;
                c3755dv.X = 1;
                if (R03.b(900L, c3755dv) == xu) {
                    return xu;
                }
                c4291fv = this;
            } catch (Exception e) {
                return new C3488cv(AbstractC1329Mu.h("Could not answer the call: ", e.getMessage()), "error", false);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            EnumC6705ow enumC6705ow4 = c3755dv.U;
            enumC0714Gw = c3755dv.T;
            Context context2 = c3755dv.S;
            c4291fv = c3755dv.R;
            Gg3.i(obj);
            enumC6705ow = enumC6705ow4;
            context = context2;
        }
        c4291fv.getClass();
        Integer numF2 = f(context);
        int iB2 = b(context);
        if (numF2 != null) {
            boolValueOf = Boolean.valueOf(numF2.intValue() == 2);
        } else if (iB2 == 0 || iB2 == 1) {
            boolValueOf = Boolean.FALSE;
        } else {
            boolValueOf = iB2 != 2 ? null : Boolean.TRUE;
        }
        if (AbstractC2894ag3.b(boolValueOf, Boolean.TRUE)) {
            C0402Dw c0402Dw = C0402Dw.a;
            C0402Dw.a(context, enumC0714Gw);
            return new C3488cv("Call answered. IMPORTANT: ab tum BILKUL CHUP raho — koi confirmation line mat bolo, kuch bhi mat bolo jab tak call khatam na ho jaye. Boss ab caller se baat kar rahe hain.", null, true);
        }
        if (AbstractC2894ag3.b(boolValueOf, Boolean.FALSE)) {
            return new C3488cv(enumC6705ow == enumC6705ow2 ? "Call uthane ki koshish ki par phone ne nahi uthayi — ho sakta hai call kat gayi ho ya ye ROM Maya ko uthane nahi deta. User se bolo khud utha le." : "Koi call connect nahi hui — shayad koi call aa hi nahi rahi thi. Normal baat jaari rakho.", enumC6705ow == enumC6705ow2 ? "blocked_by_os" : "nothing_to_do", false);
        }
        if (boolValueOf != null) {
            throw new C6288nN();
        }
        if (enumC6705ow == enumC6705ow2) {
            C0402Dw c0402Dw2 = C0402Dw.a;
            C0402Dw.a(context, enumC0714Gw);
        }
        return new C3488cv("Call uthane ka command bhej diya, par phone ye nahi bata raha ki call connect hui ya nahi. Agar user caller se baat kar raha hai to beech me mat bolo; agar koi call thi hi nahi to normal baat jaari rakho.", null, enumC6705ow == enumC6705ow2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:86:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00c0 A[SYNTHETIC] */
    public final Object e(InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        C4023ev c4023ev;
        List list;
        Iterator it;
        C8208uY0 c8208uY0;
        Object nu1;
        Object obj;
        boolean zBooleanValue;
        Object nu2;
        Object nu3;
        C4291fv c4291fv;
        if (interfaceC4174fU instanceof C4023ev) {
            c4023ev = (C4023ev) interfaceC4174fU;
            int i = c4023ev.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4023ev.W = i - Integer.MIN_VALUE;
            } else {
                c4023ev = new C4023ev(this, interfaceC4174fU);
            }
        } else {
            c4023ev = new C4023ev(this, interfaceC4174fU);
        }
        Object obj2 = c4023ev.U;
        XU xu = XU.O;
        int i2 = c4023ev.W;
        if (i2 == 0) {
            Gg3.i(obj2);
            C3488cv c3488cvD = d(context, z);
            if (c3488cvD.a || !AbstractC2894ag3.b(c3488cvD.c, "blocked_by_os") || !c(context)) {
                return c3488cvD;
            }
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            if (mayaAccessibilityService2 == null) {
                zBooleanValue = false;
            } else if (z || Build.VERSION.SDK_INT < 31) {
                if (z) {
                    list = c;
                } else {
                    list = b;
                }
                it = list.iterator();
                do {
                    if (it.hasNext()) {
                        c8208uY0 = null;
                        break;
                    }
                    try {
                        nu2 = (C8208uY0) AbstractC6552oM.K(mayaAccessibilityService2.z((String) it.next()));
                    } catch (Throwable th) {
                        nu2 = new NU1(th);
                    }
                    if (nu2 instanceof NU1) {
                        nu2 = null;
                    }
                    c8208uY0 = (C8208uY0) nu2;
                } while (c8208uY0 == null);
                if (c8208uY0 == null) {
                    zBooleanValue = false;
                } else {
                    try {
                        nu1 = Boolean.valueOf(mayaAccessibilityService2.g(c8208uY0.a));
                    } catch (Throwable th2) {
                        nu1 = new NU1(th2);
                    }
                    obj = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                    zBooleanValue = ((Boolean) nu1).booleanValue();
                }
            } else {
                try {
                    nu3 = Boolean.valueOf(mayaAccessibilityService2.performGlobalAction(10));
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                Object obj3 = Boolean.FALSE;
                if (nu3 instanceof NU1) {
                    nu3 = obj3;
                }
                if (((Boolean) nu3).booleanValue()) {
                    zBooleanValue = true;
                } else {
                    if (z) {
                        list = c;
                    } else {
                        list = b;
                    }
                    it = list.iterator();
                    do {
                        if (it.hasNext()) {
                            c8208uY0 = null;
                            break;
                        }
                        nu2 = (C8208uY0) AbstractC6552oM.K(mayaAccessibilityService2.z((String) it.next()));
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        c8208uY0 = (C8208uY0) nu2;
                    } while (c8208uY0 == null);
                    if (c8208uY0 == null) {
                        zBooleanValue = false;
                    } else {
                        nu1 = Boolean.valueOf(mayaAccessibilityService2.g(c8208uY0.a));
                        obj = Boolean.FALSE;
                        if (nu1 instanceof NU1) {
                            nu1 = obj;
                        }
                        zBooleanValue = ((Boolean) nu1).booleanValue();
                    }
                }
            }
            if (!zBooleanValue) {
                return c3488cvD;
            }
            c4023ev.R = this;
            c4023ev.S = context;
            c4023ev.T = z;
            c4023ev.W = 1;
            if (R03.b(1500L, c4023ev) == xu) {
                return xu;
            }
            c4291fv = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c4023ev.T;
            context = c4023ev.S;
            c4291fv = c4023ev.R;
            Gg3.i(obj2);
        }
        c4291fv.getClass();
        if (c(context)) {
            return new C3488cv("Phone ne call kaatne nahi di — screen pe bhi button nahi mila. Khud kaat do.", "blocked_by_os", false);
        }
        return new C3488cv(z ? "Call reject kar di (screen se)." : "Call kaat di (screen se).", null, true);
    }
}
