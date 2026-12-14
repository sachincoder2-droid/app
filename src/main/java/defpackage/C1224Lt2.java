package defpackage;

import android.content.Intent;
import android.os.Build;
import com.getmaya.android.tapsend.TapReceiveActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Lt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1224Lt2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ TapReceiveActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1224Lt2(TapReceiveActivity tapReceiveActivity, int i) {
        super(2);
        this.P = i;
        this.Q = tapReceiveActivity;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        String str;
        boolean z;
        int i = 0;
        int i2 = 2;
        int i3 = 1;
        switch (this.P) {
            case 0:
                AbstractC0493Es2 abstractC0493Es2 = (AbstractC0493Es2) obj;
                String str2 = (String) obj2;
                int i4 = TapReceiveActivity.l0;
                TapReceiveActivity tapReceiveActivity = this.Q;
                tapReceiveActivity.getClass();
                switch (abstractC0493Es2.a().ordinal()) {
                    case 1:
                        if (str2 != null) {
                            tapReceiveActivity.l().a(str2);
                        }
                        break;
                    case 2:
                        tapReceiveActivity.n(new Intent("android.settings.NFC_SETTINGS"));
                        break;
                    case 3:
                        tapReceiveActivity.n(Build.VERSION.SDK_INT >= 29 ? new Intent("android.settings.panel.action.WIFI") : new Intent("android.settings.WIFI_SETTINGS"));
                        break;
                    case 4:
                        tapReceiveActivity.n(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    case 5:
                        C9371ys2 c9371ys2 = abstractC0493Es2 instanceof C9371ys2 ? (C9371ys2) abstractC0493Es2 : null;
                        if (c9371ys2 != null && (str = c9371ys2.b) != null) {
                            tapReceiveActivity.j0 = str2;
                            tapReceiveActivity.k0.f(str);
                        }
                        break;
                    case 6:
                        tapReceiveActivity.n(new Intent("android.settings.INTERNAL_STORAGE_SETTINGS"));
                        break;
                }
                break;
            case 1:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    TapReceiveActivity tapReceiveActivity2 = this.Q;
                    int i5 = TapReceiveActivity.l0;
                    InterfaceC6123mk1 interfaceC6123mk1F = I2.f(tapReceiveActivity2.l().c, c7639sQ);
                    AbstractC8575vu2 abstractC8575vu2 = (AbstractC8575vu2) interfaceC6123mk1F.getValue();
                    if (((AbstractC8575vu2) interfaceC6123mk1F.getValue()).c()) {
                        List list = this.Q.l().l;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            z = false;
                        } else {
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                } else if (((OX1) it.next()).c) {
                                    z = true;
                                }
                            }
                        }
                    } else {
                        z = false;
                    }
                    TapReceiveActivity tapReceiveActivity3 = this.Q;
                    AbstractC1536Ot2.a(abstractC8575vu2, z, new C1121Kt2(tapReceiveActivity3, i), new C1121Kt2(tapReceiveActivity3, i3), new C1017Jt2(tapReceiveActivity3, i3), new C1017Jt2(tapReceiveActivity3, i2), new C1224Lt2(tapReceiveActivity3, i), new C1017Jt2(tapReceiveActivity3, 3), c7639sQ, 0);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7959tc1.a(ZF2.m(323459909, c7639sQ2, new C1224Lt2(this.Q, i3)), c7639sQ2, 6);
                }
                break;
        }
        return UG2.a;
    }
}
