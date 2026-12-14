package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: vh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8522vh3 {
    public static C6986pz0 a;

    public static final void a(EnumC3077bN0 enumC3077bN0, InterfaceC6289nN0 interfaceC6289nN0, C3594dI2 c3594dI2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-709389590);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(enumC3077bN0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(c3594dI2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
            } else {
                c7639sQ.V();
            }
            int i3 = i2 & (-113);
            c7639sQ.s();
            if (enumC3077bN0 == EnumC3077bN0.ON_DESTROY) {
                throw new IllegalArgumentException("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
            }
            InterfaceC6123mk1 interfaceC6123mk1O = T03.o(c3594dI2, c7639sQ);
            boolean zG = ((i3 & 14) == 4) | c7639sQ.g(interfaceC6123mk1O) | c7639sQ.i(interfaceC6289nN0);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C7081qK0(interfaceC6289nN0, enumC3077bN0, interfaceC6123mk1O, 2);
                c7639sQ.l0(objQ);
            }
            A03.a(interfaceC6289nN0, (InterfaceC0139Bi0) objQ, c7639sQ);
        }
        InterfaceC6289nN0 interfaceC6289nN1 = interfaceC6289nN0;
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) enumC3077bN0, (Object) interfaceC6289nN1, (InterfaceC0347Di0) c3594dI2, i, 26);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(X02 x02, float f, InterfaceC9302yd interfaceC9302yd, InterfaceC4174fU interfaceC4174fU) {
        O02 o02;
        C4964iQ1 c4964iQ1;
        if (interfaceC4174fU instanceof O02) {
            o02 = (O02) interfaceC4174fU;
            int i = o02.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                o02.T = i - Integer.MIN_VALUE;
            } else {
                o02 = new O02(interfaceC4174fU);
            }
        } else {
            o02 = new O02(interfaceC4174fU);
        }
        Object obj = o02.S;
        Object obj2 = XU.O;
        int i2 = o02.T;
        if (i2 == 0) {
            Gg3.i(obj);
            C4964iQ1 c4964iQ2 = new C4964iQ1();
            InterfaceC0555Fi0 p02 = new P02(f, interfaceC9302yd, c4964iQ2, null);
            o02.R = c4964iQ2;
            o02.T = 1;
            if (x02.c(EnumC8802wk1.O, p02, o02) == obj2) {
                return obj2;
            }
            c4964iQ1 = c4964iQ2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4964iQ1 = o02.R;
            Gg3.i(obj);
        }
        return new Float(c4964iQ1.O);
    }
}
