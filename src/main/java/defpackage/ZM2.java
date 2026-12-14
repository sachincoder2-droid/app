package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes.dex */
public final class ZM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ CG2 T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZM2(CG2 cg2, S72 s72, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, boolean z, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = cg2;
        this.U = s72;
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
        this.a0 = z;
        this.b0 = interfaceC6123mk5;
        this.c0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((ZM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ZM2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0121  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x0142  */
    /* JADX WARN: Code duplicated, block: B:63:0x0154  */
    /* JADX WARN: Code duplicated, block: B:64:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0173  */
    /* JADX WARN: Code duplicated, block: B:66:0x0182  */
    /* JADX WARN: Code duplicated, block: B:67:0x0192  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bb  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2422Xh0 c2422Xh0;
        T7 t7;
        int i;
        String strB;
        C2221Vj c2221Vj;
        String strA;
        EnumC2318Wh0 enumC2318Wh0;
        int i2;
        String str;
        T7 t8;
        String str2;
        Object objJ;
        C2630Zh0 c2630Zh0;
        Object objH;
        int i3 = 2;
        XU xu = XU.O;
        int i4 = this.S;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Y;
        CG2 cg2 = this.T;
        InterfaceC6123mk1 interfaceC6123mk2 = this.X;
        Context context = this.V;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    Gg3.i(obj);
                    objJ = obj;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                    objH = obj;
                }
                c2422Xh0 = (C2422Xh0) objH;
                ArrayList arrayList = AbstractC6827pN2.a;
                interfaceC6123mk2.setValue(Boolean.FALSE);
                this.b0.setValue(AbstractC8646w93.b(context));
                if (c2422Xh0 != null) {
                    i = c2422Xh0.c;
                    if (i == 0) {
                        strB = cg2.a(new Object[0], R.string.settings_voice_free_used_none);
                    } else {
                        strB = cg2.b(new Object[]{String.valueOf(i)}, i);
                    }
                    c2221Vj = c2422Xh0.a;
                    if (c2221Vj != null || (str2 = c2221Vj.a) == null) {
                        strA = null;
                    } else {
                        if (!(!AbstractC8011tn2.o(str2))) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            strA = cg2.a(new Object[]{str2}, R.string.settings_voice_free_keeping);
                        } else {
                            strA = null;
                        }
                    }
                    enumC2318Wh0 = c2422Xh0.b;
                    if (enumC2318Wh0 == null) {
                        i2 = -1;
                    } else {
                        i2 = AbstractC6291nN2.a[enumC2318Wh0.ordinal()];
                    }
                    switch (i2) {
                        case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                            str = c2221Vj != null ? c2221Vj.a : null;
                            if (str == null) {
                                str = "";
                            }
                            t7 = new T7(true, cg2.a(new Object[]{str, strB}, R.string.settings_voice_free_ok));
                            break;
                        case 0:
                        default:
                            throw new C6288nN();
                        case 1:
                            t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[0], R.string.settings_voice_free_list_unreachable));
                            break;
                        case 2:
                            t8 = new T7(false, cg2.a(new Object[0], R.string.settings_voice_free_no_models));
                            t7 = t8;
                            break;
                        case 3:
                            t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[0], R.string.settings_voice_free_day_limit));
                            break;
                        case 4:
                            t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[0], R.string.settings_voice_free_minute_limit));
                            break;
                        case 5:
                            t8 = new T7(false, cg2.a(new Object[0], R.string.settings_voice_free_no_credit));
                            t7 = t8;
                            break;
                        case 6:
                            t8 = new T7(false, cg2.a(new Object[0], R.string.settings_voice_free_bad_key));
                            t7 = t8;
                            break;
                        case 7:
                            t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[0], R.string.settings_voice_free_unreachable));
                            break;
                        case 8:
                            t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[]{strB}, R.string.settings_voice_free_none_worked));
                            break;
                    }
                } else {
                    t7 = new T7(false, cg2.a(new Object[0], R.string.settings_voice_agentic_check_unfinished));
                }
                interfaceC6123mk1.setValue(t7);
                InterfaceC6123mk1 interfaceC6123mk3 = this.c0;
                interfaceC6123mk3.setValue(Integer.valueOf(((Number) interfaceC6123mk3.getValue()).intValue() + 1));
                return ug2;
            }
            Gg3.i(obj);
            this.S = 1;
            objJ = AbstractC6827pN2.j(this, this.W, context);
            if (objJ == xu) {
                return xu;
            }
            String str3 = (String) objJ;
            if (AbstractC8011tn2.o(str3)) {
                ArrayList arrayList2 = AbstractC6827pN2.a;
                interfaceC6123mk2.setValue(Boolean.FALSE);
                interfaceC6123mk1.setValue(new T7(false, cg2.a(new Object[0], this.U.r() ? R.string.settings_voice_agentic_saved_key_shut : R.string.settings_voice_agentic_paste_or_key)));
                return ug2;
            }
            ArrayList arrayList3 = AbstractC6827pN2.a;
            String str4 = (String) this.Z.getValue();
            C7091qM2 c7091qM2 = C7091qM2.W;
            if (AbstractC2110Uh0.c(str4)) {
                Context applicationContext = context.getApplicationContext();
                List list = X7.q;
                c2630Zh0 = new C2630Zh0(new C1951St1(str4, str3, AbstractC6235n93.c()), new E0(applicationContext, 9), new C6742p4(applicationContext, i3), c7091qM2);
            } else {
                c2630Zh0 = null;
            }
            if (c2630Zh0 == null) {
                interfaceC6123mk2.setValue(Boolean.FALSE);
                return ug2;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            YM2 ym2 = new YM2(c2630Zh0, this.a0, null);
            this.S = 2;
            objH = AbstractC5030if3.h(executorC8203uX, ym2, this);
            if (objH == xu) {
                return xu;
            }
            c2422Xh0 = (C2422Xh0) objH;
            ArrayList arrayList4 = AbstractC6827pN2.a;
            interfaceC6123mk2.setValue(Boolean.FALSE);
            this.b0.setValue(AbstractC8646w93.b(context));
            if (c2422Xh0 != null) {
                i = c2422Xh0.c;
                if (i == 0) {
                    strB = cg2.a(new Object[0], R.string.settings_voice_free_used_none);
                } else {
                    strB = cg2.b(new Object[]{String.valueOf(i)}, i);
                }
                c2221Vj = c2422Xh0.a;
                if (c2221Vj != null) {
                    strA = null;
                } else {
                    strA = null;
                }
                enumC2318Wh0 = c2422Xh0.b;
                if (enumC2318Wh0 == null) {
                    i2 = -1;
                } else {
                    i2 = AbstractC6291nN2.a[enumC2318Wh0.ordinal()];
                }
                switch (i2) {
                    case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                        if (c2221Vj != null) {
                        }
                        if (str == null) {
                            str = "";
                        }
                        t7 = new T7(true, cg2.a(new Object[]{str, strB}, R.string.settings_voice_free_ok));
                        break;
                    case 0:
                    default:
                        throw new C6288nN();
                    case 1:
                        t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[0], R.string.settings_voice_free_list_unreachable));
                        break;
                    case 2:
                        t8 = new T7(false, cg2.a(new Object[0], R.string.settings_voice_free_no_models));
                        t7 = t8;
                        break;
                    case 3:
                        t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[0], R.string.settings_voice_free_day_limit));
                        break;
                    case 4:
                        t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[0], R.string.settings_voice_free_minute_limit));
                        break;
                    case 5:
                        t8 = new T7(false, cg2.a(new Object[0], R.string.settings_voice_free_no_credit));
                        t7 = t8;
                        break;
                    case 6:
                        t8 = new T7(false, cg2.a(new Object[0], R.string.settings_voice_free_bad_key));
                        t7 = t8;
                        break;
                    case 7:
                        t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[0], R.string.settings_voice_free_unreachable));
                        break;
                    case 8:
                        t7 = AbstractC6827pN2.o(strA, cg2.a(new Object[]{strB}, R.string.settings_voice_free_none_worked));
                        break;
                }
            } else {
                t7 = new T7(false, cg2.a(new Object[0], R.string.settings_voice_agentic_check_unfinished));
            }
            interfaceC6123mk1.setValue(t7);
            InterfaceC6123mk1 interfaceC6123mk4 = this.c0;
            interfaceC6123mk4.setValue(Integer.valueOf(((Number) interfaceC6123mk4.getValue()).intValue() + 1));
            return ug2;
        } catch (Exception unused) {
            c2422Xh0 = null;
        }
    }
}
