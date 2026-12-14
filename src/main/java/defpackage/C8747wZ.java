package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: renamed from: wZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8747wZ extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C8747wZ(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.a) {
            case 0:
                C9283yZ c9283yZ = (C9283yZ) this.b;
                try {
                    c9283yZ.d(new C8479vZ(D70.f0, (String) null, c9283yZ.h, 10));
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 1:
                ((C1526Or0) this.b).l = 1000L;
                ((C1526Or0) this.b).e();
                break;
            case 2:
            default:
                super.onAvailable(network);
                break;
            case 3:
                C2363Ws1 c2363Ws1 = C2363Ws1.a;
                if (c2363Ws1.f(this)) {
                    C2363Ws1.s("TTS-LOCAL pack " + C2363Ws1.b.a + ": an unmetered network is here, starting the download");
                    c2363Ws1.d((Context) this.b);
                }
                break;
            case 4:
                C5730lH1 c5730lH1 = (C5730lH1) this.b;
                AbstractC5030if3.f(c5730lH1.v, null, 0, new KG1(c5730lH1, network, null), 3);
                break;
            case 5:
                ((NR1) this.b).i = 1000L;
                if (((NR1) this.b).h && ((NR1) this.b).g == null) {
                    ((NR1) this.b).j();
                    break;
                }
                break;
            case 6:
                C0853Ie2 c0853Ie2 = (C0853Ie2) this.b;
                AbstractC5030if3.f(c0853Ie2.d, null, 0, new C0645Ge2(c0853Ie2, null), 3);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 2:
                Ki3 ki3W = Ki3.w();
                int i = AbstractC6135mn1.a;
                networkCapabilities.toString();
                ki3W.getClass();
                C5867ln1 c5867ln1 = (C5867ln1) this.b;
                c5867ln1.b(AbstractC6135mn1.a(c5867ln1.f));
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        String str = null;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                C9283yZ c9283yZ = (C9283yZ) obj;
                try {
                    c9283yZ.d(new C8479vZ(D70.g0, str, c9283yZ.h, 10));
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 2:
                Ki3 ki3W = Ki3.w();
                int i = AbstractC6135mn1.a;
                ki3W.getClass();
                C5867ln1 c5867ln1 = (C5867ln1) obj;
                c5867ln1.b(AbstractC6135mn1.a(c5867ln1.f));
                break;
            case 6:
                C0853Ie2 c0853Ie2 = (C0853Ie2) obj;
                AbstractC5030if3.f(c0853Ie2.d, null, 0, new C0749He2(c0853Ie2, null), 3);
                break;
            default:
                super.onLost(network);
                break;
        }
    }
}
