package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* JADX INFO: renamed from: hz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4843hz extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C6014mL1 S;
    public C1865Ry T;
    public int U;
    public final /* synthetic */ C5109iz V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4843hz(C5109iz c5109iz, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c5109iz;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4843hz) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4843hz(this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C6014mL1 c6014mL1;
        C1865Ry c1865Ry;
        String str = this.W;
        XU xu = XU.O;
        int i = this.U;
        C5109iz c5109iz = this.V;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1865Ry = this.T;
                c6014mL1 = this.S;
                Gg3.i(obj);
            }
            C1761Qy c1761Qy = (C1761Qy) obj;
            c6014mL1.e();
            c1865Ry.c();
            return c1761Qy;
        }
        Gg3.i(obj);
        this.U = 1;
        obj = C5109iz.a(c5109iz, this);
        if (obj == xu) {
            return xu;
        }
        C6014mL1 c6014mL2 = (C6014mL1) obj;
        if (c6014mL2 == null) {
            c5109iz.getClass();
            return new C1761Qy("Camera service nahi mil paayi — is phone pe camera abhi available nahi hai.", null, false);
        }
        C1865Ry c1865Ry2 = new C1865Ry(0);
        c1865Ry2.P.g(EnumC3344cN0.S);
        C8849ww0 c8849ww0 = new C8849ww0(0);
        c8849ww0.b.p(C0091Aw0.P, 1);
        C9653zw0 c9653zw0C = c8849ww0.c();
        try {
            c6014mL2.e();
            c6014mL2.a(c1865Ry2, C5109iz.b(c5109iz, str), c9653zw0C);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", AbstractC6079mb1.f("Maya_", C5109iz.c(c5109iz), "_", C5109iz.d(str), ".jpg"));
            contentValues.put("mime_type", "image/jpeg");
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.put("relative_path", "Pictures/Maya");
            }
            Context context = c5109iz.a;
            C6956pr2 c6956pr2 = new C6956pr2(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            this.S = c6014mL2;
            this.T = c1865Ry2;
            this.U = 2;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            c9653zw0C.H(c6956pr2, AbstractC4986iW.i(context), new C7398rW2(12, str, c2181Uz, c5109iz));
            Object objU = c2181Uz.u();
            if (objU == xu) {
                return xu;
            }
            c6014mL1 = c6014mL2;
            obj = objU;
            c1865Ry = c1865Ry2;
            C1761Qy c1761Qy2 = (C1761Qy) obj;
            c6014mL1.e();
            c1865Ry.c();
            return c1761Qy2;
        } catch (Exception e) {
            c1865Ry2.c();
            c5109iz.getClass();
            String strD = C5109iz.d(str);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            return new C1761Qy(AbstractC7055qD2.k(strD, " camera khul nahi paya (", message, ")."), null, false);
        }
    }
}
