package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.util.Size;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: xu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9111xu2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ List S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ List U;
    public final /* synthetic */ List V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9111xu2(List list, Context context, List list2, List list3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = list;
        this.T = context;
        this.U = list2;
        this.V = list3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9111xu2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9111xu2(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0010 A[SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Bitmap bitmap;
        C6613ob c6613ob;
        Gg3.i(obj);
        Context context = this.T;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.S.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Uri uri = (Uri) this.U.get(iIntValue);
            String strE = (String) AbstractC6552oM.L(iIntValue, this.V);
            Set set = AbstractC9647zu2.a;
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    Size size = new Size(192, 192);
                    String scheme = uri.getScheme();
                    if (scheme == null) {
                        nu1 = null;
                    } else {
                        int iHashCode = scheme.hashCode();
                        if (iHashCode != 3143036) {
                            if (iHashCode == 951530617 && scheme.equals("content")) {
                                nu1 = context.getContentResolver().loadThumbnail(uri, size, null);
                            } else {
                                nu1 = null;
                            }
                        } else if (scheme.equals("file")) {
                            String path = uri.getPath();
                            if (path != null) {
                                File file = new File(path);
                                if (strE == null) {
                                    strE = AbstractC0817Hv2.e(null);
                                }
                                nu1 = (AbstractC8011tn2.u(strE, "video/", false) || AbstractC9647zu2.a.contains(AbstractC3946ed0.i(file).toLowerCase(Locale.ROOT))) ? ThumbnailUtils.createVideoThumbnail(file, size, null) : ThumbnailUtils.createImageThumbnail(file, size, null);
                            }
                        } else {
                            nu1 = null;
                        }
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    bitmap = (Bitmap) nu1;
                    c6613ob = bitmap != null ? new C6613ob(bitmap) : null;
                    if (c6613ob != null) {
                        arrayList.add(c6613ob);
                    }
                }
                bitmap = null;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (bitmap != null) {
            }
            if (c6613ob != null) {
                arrayList.add(c6613ob);
            }
        }
        return arrayList;
    }
}
