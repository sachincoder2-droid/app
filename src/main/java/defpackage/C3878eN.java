package defpackage;

import android.graphics.Rect;
import android.media.MediaCodec;
import android.util.Size;
import java.util.Comparator;

/* JADX INFO: renamed from: eN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3878eN implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C3878eN(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                for (InterfaceC0139Bi0 interfaceC0139Bi0 : (InterfaceC0139Bi0[]) this.b) {
                    int iC = B52.c((Comparable) interfaceC0139Bi0.k(obj), (Comparable) interfaceC0139Bi0.k(obj2));
                    if (iC != 0) {
                        return iC;
                    }
                }
                return 0;
            case 1:
                return ((Number) ((InterfaceC0555Fi0) this.b).j(obj, obj2)).intValue();
            case 2:
                C7468rm c7468rm = (C7468rm) obj2;
                ((C5597kn) this.b).getClass();
                Class cls = ((C7468rm) obj).a.j;
                int i = 1;
                int i2 = cls == MediaCodec.class ? 2 : cls == HK1.class ? 0 : 1;
                Class cls2 = c7468rm.a.j;
                if (cls2 == MediaCodec.class) {
                    i = 2;
                } else if (cls2 == HK1.class) {
                    i = 0;
                }
                return i2 - i;
            default:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                int width = size.getWidth();
                Rect rect = (Rect) this.b;
                return (Math.abs(size.getHeight() - rect.height()) + Math.abs(width - rect.width())) - (Math.abs(size2.getHeight() - rect.height()) + Math.abs(size2.getWidth() - rect.width()));
        }
    }
}
