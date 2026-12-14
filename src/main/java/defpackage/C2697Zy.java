package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* JADX INFO: renamed from: Zy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2697Zy extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5109iz T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2697Zy(C5109iz c5109iz, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5109iz;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2697Zy) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2697Zy(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5109iz c5109iz = this.T;
            C9653zw0 c9653zw0 = c5109iz.j;
            if (c9653zw0 == null) {
                return new C1761Qy("Camera ready nahi hai.", null, false);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", AbstractC6079mb1.f("Maya_", C5109iz.c(c5109iz), "_", C5109iz.d(this.U), ".jpg"));
            contentValues.put("mime_type", "image/jpeg");
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.put("relative_path", "Pictures/Maya");
            }
            Context context = c5109iz.a;
            C6956pr2 c6956pr2 = new C6956pr2(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            this.S = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            c9653zw0.H(c6956pr2, AbstractC4986iW.i(context), new LW1(c2181Uz, 12));
            obj = c2181Uz.u();
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
