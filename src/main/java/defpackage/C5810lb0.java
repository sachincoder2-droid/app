package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: lb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5810lb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5810lb0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5810lb0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5810lb0 c5810lb0 = new C5810lb0(this.U, interfaceC4174fU);
        c5810lb0.T = obj;
        return c5810lb0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0124  */
    /* JADX WARN: Code duplicated, block: B:52:0x0132  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00f7, please report this as an issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object objH;
        C2020Tk2 c2020Tk2;
        Object value;
        C4204fb0 c4204fb0;
        AK2 ak2;
        C9226yK2 c9226yK2;
        int i;
        XU xu = XU.O;
        int i2 = this.S;
        Object c4204fb1 = C4472gb0.a;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(obj);
                do {
                    c2020Tk2 = AbstractC6078mb0.h;
                    if (c2020Tk2 == null && c2020Tk2.c()) {
                        C3669db0 c3669db0 = AbstractC6078mb0.a;
                        if (!AbstractC6078mb0.f(this.U)) {
                            this.S = 1;
                        }
                    }
                    C3669db0 c3669db1 = AbstractC6078mb0.a;
                    if (!AbstractC6078mb0.f(this.U)) {
                        C2544Yl2 c2544Yl2 = AbstractC6078mb0.i;
                        value = AbstractC6078mb0.e.getValue();
                        if (value instanceof C4204fb0) {
                            c4204fb0 = (C4204fb0) value;
                        } else {
                            c4204fb0 = null;
                        }
                        if (c4204fb0 != null) {
                            c4204fb1 = c4204fb0;
                        }
                        c2544Yl2.getClass();
                        c2544Yl2.j(null, c4204fb1);
                    }
                    return ug2;
                } while (R03.b(300L, this) != xu);
                return xu;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objH = obj;
            ak2 = (AK2) objH;
            if (ak2 instanceof C9226yK2) {
                AbstractC3806e6.c("FACE detector ready");
                C2544Yl2 c2544Yl3 = AbstractC6078mb0.i;
                C4740hb0 c4740hb0 = C4740hb0.a;
                c2544Yl3.getClass();
                c2544Yl3.j(null, c4740hb0);
                return ug2;
            }
            File file = AbstractC3806e6.a;
            c9226yK2 = (C9226yK2) ak2;
            int i3 = c9226yK2.a;
            AbstractC3806e6.c("FACE detector download failed " + AbstractC7055qD2.z(i3) + " " + c9226yK2.b);
            C2544Yl2 c2544Yl4 = AbstractC6078mb0.i;
            i = c9226yK2.a;
            if (i != 6) {
                c4204fb1 = new C4204fb0(i, c9226yK2.b);
            }
            c2544Yl4.getClass();
            c2544Yl4.j(null, c4204fb1);
            return ug2;
        }
        Gg3.i(obj);
        C2020Tk2 c2020Tk3 = AbstractC6078mb0.h;
        if (c2020Tk3 != null && c2020Tk3.c()) {
            C2544Yl2 c2544Yl5 = AbstractC6078mb0.i;
            C3936eb0 c3936eb0 = new C3936eb0(0L, 246892L);
            c2544Yl5.getClass();
            c2544Yl5.j(null, c3936eb0);
            do {
                c2020Tk2 = AbstractC6078mb0.h;
                if (c2020Tk2 == null) {
                }
                C3669db0 c3669db2 = AbstractC6078mb0.a;
                if (!AbstractC6078mb0.f(this.U)) {
                    C2544Yl2 c2544Yl6 = AbstractC6078mb0.i;
                    value = AbstractC6078mb0.e.getValue();
                    if (value instanceof C4204fb0) {
                        c4204fb0 = (C4204fb0) value;
                    } else {
                        c4204fb0 = null;
                    }
                    if (c4204fb0 != null) {
                        c4204fb1 = c4204fb0;
                    }
                    c2544Yl6.getClass();
                    c2544Yl6.j(null, c4204fb1);
                }
                return ug2;
            } while (R03.b(300L, this) != xu);
            return xu;
        }
        try {
            nu1 = AbstractC7291r63.d("V+VWCrcycZx2shj3IZvkM1D/ThOqbQ==");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = "https://getmaya.online";
        }
        String strV0 = AbstractC5868ln2.v0((String) nu1, '/');
        String strX = AbstractC5868ln2.X("https://", strV0);
        String strL0 = AbstractC5868ln2.l0(strX, '/', strX);
        C3669db0 c3669db3 = AbstractC6078mb0.a;
        File fileE = AbstractC6078mb0.e(this.U, AbstractC6078mb0.a);
        C2544Yl2 c2544Yl7 = AbstractC6078mb0.i;
        C3936eb0 c3936eb1 = new C3936eb0(0L, 246892L);
        c2544Yl7.getClass();
        c2544Yl7.j(null, c3936eb1);
        C3208br2 c3208br2 = CK2.a;
        String strConcat = strV0.concat("/models/face/v1/yunet_640.tflite");
        MP mp = MP.p0;
        this.S = 2;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new BK2(strConcat, strL0, fileE, 246892L, "5ed5fc93b91677fd1e796daf6554c313f2ff8d9b3c5321f71a1a1c60d71051f3", mp, null), this);
        if (objH == xu) {
            return xu;
        }
        ak2 = (AK2) objH;
        if (ak2 instanceof C9226yK2) {
            AbstractC3806e6.c("FACE detector ready");
            C2544Yl2 c2544Yl8 = AbstractC6078mb0.i;
            C4740hb0 c4740hb1 = C4740hb0.a;
            c2544Yl8.getClass();
            c2544Yl8.j(null, c4740hb1);
            return ug2;
        }
        File file2 = AbstractC3806e6.a;
        c9226yK2 = (C9226yK2) ak2;
        int i4 = c9226yK2.a;
        AbstractC3806e6.c("FACE detector download failed " + AbstractC7055qD2.z(i4) + " " + c9226yK2.b);
        C2544Yl2 c2544Yl9 = AbstractC6078mb0.i;
        i = c9226yK2.a;
        if (i != 6) {
            c4204fb1 = new C4204fb0(i, c9226yK2.b);
        }
        c2544Yl9.getClass();
        c2544Yl9.j(null, c4204fb1);
        return ug2;
    }
}
