package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: renamed from: j90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5160j90 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5160j90(int i, InterfaceC4174fU interfaceC4174fU, String str) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5160j90) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5160j90 c5160j90 = new C5160j90(this.U, interfaceC4174fU, this.T);
        c5160j90.S = obj;
        return c5160j90;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        String str = this.T;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            while (true) {
                int i2 = i * 2;
                if (Math.max(options.outWidth, options.outHeight) / i2 < this.U) {
                    break;
                }
                i = i2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options2);
            nu1 = bitmapDecodeFile != null ? new C6613ob(bitmapDecodeFile) : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
