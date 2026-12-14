package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: renamed from: xr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9096xr implements InterfaceC9330yi2 {
    public static final C8828wr a = new C8828wr();

    @Override // defpackage.InterfaceC9330yi2
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.InterfaceC9330yi2
    public final String b(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : AbstractC2894ag3.b(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.InterfaceC9330yi2
    public final boolean c() {
        boolean z = C8560vr.d;
        return C8560vr.d;
    }

    @Override // defpackage.InterfaceC9330yi2
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            ZE1 ze1 = ZE1.a;
            parameters.setApplicationProtocols((String[]) C6718oz0.e(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
