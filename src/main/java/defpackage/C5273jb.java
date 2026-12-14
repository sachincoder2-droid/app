package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;

/* JADX INFO: renamed from: jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5273jb {
    public final Context a;

    public C5273jb(Context context, int i) {
        switch (i) {
            case 1:
                this.a = context;
                break;
            default:
                this.a = context.getApplicationContext();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(C6586oU1 c6586oU1, InterfaceC4174fU interfaceC4174fU) {
        C5007ib c5007ib;
        C5273jb c5273jb;
        if (interfaceC4174fU instanceof C5007ib) {
            c5007ib = (C5007ib) interfaceC4174fU;
            int i = c5007ib.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5007ib.V = i - Integer.MIN_VALUE;
            } else {
                c5007ib = new C5007ib(this, interfaceC4174fU);
            }
        } else {
            c5007ib = new C5007ib(this, interfaceC4174fU);
        }
        Object objU = c5007ib.T;
        XU xu = XU.O;
        int i2 = c5007ib.V;
        if (i2 == 0) {
            Gg3.i(objU);
            if (!(c6586oU1 instanceof C6586oU1)) {
                throw new IllegalArgumentException("Unknown font type: " + c6586oU1);
            }
            c5007ib.R = this;
            c5007ib.S = c6586oU1;
            c5007ib.V = 2;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(c5007ib));
            c2181Uz.w();
            int i3 = c6586oU1.a;
            C5541kb c5541kb = new C5541kb(c2181Uz, c6586oU1);
            ThreadLocal threadLocal = AbstractC8461vU1.a;
            Context context = this.a;
            if (context.isRestricted()) {
                c5541kb.a(-4);
            } else {
                AbstractC8461vU1.b(context, i3, new TypedValue(), 0, c5541kb, false);
            }
            objU = c2181Uz.u();
            if (objU == xu) {
                return xu;
            }
            c5273jb = this;
        } else {
            if (i2 == 1) {
                Gg3.i(objU);
                return objU;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6586oU1 = c5007ib.S;
            c5273jb = c5007ib.R;
            Gg3.i(objU);
        }
        return Wb3.e((Typeface) objU, c6586oU1.d, c5273jb.a);
    }

    public Typeface b(C6586oU1 c6586oU1) {
        Object nu1;
        Typeface typefaceA;
        if (!(c6586oU1 instanceof C6586oU1)) {
            return null;
        }
        int i = c6586oU1.e;
        boolean zB = AbstractC6235n93.b(i, 0);
        Context context = this.a;
        if (zB) {
            typefaceA = AbstractC8461vU1.a(context, c6586oU1.a);
        } else {
            if (!AbstractC6235n93.b(i, 1)) {
                if (AbstractC6235n93.b(i, 2)) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) AbstractC6235n93.f(c6586oU1.e)));
            }
            try {
                nu1 = AbstractC8461vU1.a(context, c6586oU1.a);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            typefaceA = (Typeface) (nu1 instanceof NU1 ? null : nu1);
        }
        return Wb3.e(typefaceA, c6586oU1.d, context);
    }
}
