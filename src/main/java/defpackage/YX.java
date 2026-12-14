package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class YX implements InterfaceC9330yi2 {
    public final XX a;
    public InterfaceC9330yi2 b;

    public YX(XX xx) {
        this.a = xx;
    }

    @Override // defpackage.InterfaceC9330yi2
    public final boolean a(SSLSocket sSLSocket) {
        return this.a.a(sSLSocket);
    }

    @Override // defpackage.InterfaceC9330yi2
    public final String b(SSLSocket sSLSocket) {
        InterfaceC9330yi2 interfaceC9330yi2E = e(sSLSocket);
        if (interfaceC9330yi2E != null) {
            return interfaceC9330yi2E.b(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.InterfaceC9330yi2
    public final boolean c() {
        return true;
    }

    @Override // defpackage.InterfaceC9330yi2
    public final void d(SSLSocket sSLSocket, String str, List list) {
        InterfaceC9330yi2 interfaceC9330yi2E = e(sSLSocket);
        if (interfaceC9330yi2E != null) {
            interfaceC9330yi2E.d(sSLSocket, str, list);
        }
    }

    public final synchronized InterfaceC9330yi2 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
