package defpackage;

import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;

/* JADX INFO: renamed from: ld2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5822ld2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0853Ie2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5822ld2(C0853Ie2 c0853Ie2, int i) {
        super(1);
        this.P = i;
        this.Q = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.G();
                break;
            case 1:
                this.Q.z((String) obj, null, false);
                break;
            default:
                NsdServiceInfo nsdServiceInfo = (NsdServiceInfo) obj;
                C0853Ie2 c0853Ie2 = this.Q;
                c0853Ie2.getClass();
                InetAddress host = nsdServiceInfo.getHost();
                String hostAddress = host != null ? host.getHostAddress() : null;
                if (hostAddress != null) {
                    AbstractC5030if3.f(c0853Ie2.d, null, 0, new C3686de2(c0853Ie2, hostAddress, nsdServiceInfo.getPort() > 0 ? nsdServiceInfo.getPort() : 80, null), 3);
                }
                break;
        }
        return UG2.a;
    }
}
