package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Size;

/* JADX INFO: renamed from: xD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8929xD1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Uri U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8929xD1(Context context, Uri uri, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = uri;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8929xD1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8929xD1 c8929xD1 = new C8929xD1(this.T, this.U, this.V, interfaceC4174fU);
        c8929xD1.S = obj;
        return c8929xD1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Uri uri = this.U;
        long j = this.V;
        try {
            int i = Build.VERSION.SDK_INT;
            Context context = this.T;
            Bitmap bitmapLoadThumbnail = i >= 29 ? context.getContentResolver().loadThumbnail(uri, new Size(320, 320), null) : MediaStore.Images.Thumbnails.getThumbnail(context.getContentResolver(), j, 1, null);
            nu1 = bitmapLoadThumbnail != null ? new C6613ob(bitmapLoadThumbnail) : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
