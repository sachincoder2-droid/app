package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: renamed from: gy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4572gy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ AbstractC6978px0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4572gy0(InterfaceC4174fU interfaceC4174fU, AbstractC6978px0 abstractC6978px0, Context context) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = abstractC6978px0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4572gy0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4572gy0(interfaceC4174fU, this.U, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
                return (AbstractC2694Zx0) obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return (AbstractC2694Zx0) obj;
        }
        Gg3.i(obj);
        Context applicationContext = this.T.getApplicationContext();
        AbstractC6978px0 abstractC6978px0 = this.U;
        if (!(abstractC6978px0 instanceof C6442nx0)) {
            if (!(abstractC6978px0 instanceof C6710ox0)) {
                throw new C6288nN();
            }
            C6042mS1 c6042mS1 = ((C6710ox0) abstractC6978px0).a;
            C5642ky0 c5642ky0 = C5642ky0.a;
            String str = c6042mS1.a;
            this.S = 2;
            obj = C5642ky0.a(applicationContext, str, c6042mS1.d, c6042mS1.g, null, c6042mS1.b, false, this);
            if (obj == xu) {
                return xu;
            }
            return (AbstractC2694Zx0) obj;
        }
        C8585vx0 c8585vx0 = ((C6442nx0) abstractC6978px0).a;
        C5642ky0 c5642ky1 = C5642ky0.a;
        String str2 = c8585vx0.b;
        try {
            boolean zIsFile = false;
            if (AbstractC8011tn2.u(str2, "content://", false)) {
                InputStream inputStreamOpenInputStream = applicationContext.getContentResolver().openInputStream(Uri.parse(str2));
                if (inputStreamOpenInputStream != null) {
                    AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                    zIsFile = true;
                }
            } else {
                zIsFile = new File(str2).isFile();
            }
            nu1 = Boolean.valueOf(zIsFile);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (((Boolean) nu1).booleanValue()) {
            return new C1862Rx0(c8585vx0.b);
        }
        if (c8585vx0.j.length() == 0) {
            return C1966Sx0.a;
        }
        C5642ky0 c5642ky2 = C5642ky0.a;
        C2296Wb2 c2296Wb2 = new C2296Wb2(c8585vx0.e, c8585vx0.f, "custom", c8585vx0.d);
        this.S = 1;
        obj = C5642ky0.a(applicationContext, c8585vx0.j, c8585vx0.i, c8585vx0.c, c2296Wb2, c8585vx0.k, true, this);
        if (obj == xu) {
            return xu;
        }
        return (AbstractC2694Zx0) obj;
    }
}
