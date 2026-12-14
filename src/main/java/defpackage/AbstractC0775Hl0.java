package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Hl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0775Hl0 implements InterfaceC3035bC2 {
    public final Context a;

    public AbstractC0775Hl0(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C0567Fl0 c0567Fl0;
        AbstractC0775Hl0 abstractC0775Hl0;
        String str;
        if (interfaceC4174fU instanceof C0567Fl0) {
            c0567Fl0 = (C0567Fl0) interfaceC4174fU;
            int i = c0567Fl0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0567Fl0.V = i - Integer.MIN_VALUE;
            } else {
                c0567Fl0 = new C0567Fl0(this, interfaceC4174fU);
            }
        } else {
            c0567Fl0 = new C0567Fl0(this, interfaceC4174fU);
        }
        Object objA = c0567Fl0.T;
        XU xu = XU.O;
        int i2 = c0567Fl0.V;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC0555Fi0 = c0567Fl0.S;
                abstractC0775Hl0 = c0567Fl0.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        C8179uR c8179uRI = C8179uR.c.I(this.a);
        c0567Fl0.R = this;
        c0567Fl0.S = interfaceC0555Fi0;
        c0567Fl0.V = 1;
        objA = c8179uRI.a("github", c0567Fl0);
        if (objA == xu) {
            return xu;
        }
        abstractC0775Hl0 = this;
        String str2 = (String) objA;
        if (str2 == null) {
            return AbstractC0094Ax.r("success", "message", "GitHub abhi connect nahi hai. Settings → Connectors me jaake GitHub link kar do, phir bolna.", false);
        }
        abstractC0775Hl0.getClass();
        C8447vR c8447vRB = C8179uR.c.I(abstractC0775Hl0.a).a.b("github");
        if (c8447vRB == null || (str = c8447vRB.e) == null || !(true ^ AbstractC8011tn2.o(str))) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C0671Gl0 c0671Gl0 = new C0671Gl0(interfaceC0555Fi0, str2, str, null);
        c0567Fl0.R = null;
        c0567Fl0.S = null;
        c0567Fl0.V = 2;
        objA = AbstractC5030if3.h(executorC8203uX, c0671Gl0, c0567Fl0);
        return objA == xu ? xu : objA;
    }
}
