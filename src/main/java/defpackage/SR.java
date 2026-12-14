package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes2.dex */
public final class SR implements InterfaceC9330yi2 {
    public static final RR a = new RR();

    @Override // defpackage.InterfaceC9330yi2
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.InterfaceC9330yi2
    public final String b(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.InterfaceC9330yi2
    public final boolean c() {
        boolean z = QR.d;
        return QR.d;
    }

    @Override // defpackage.InterfaceC9330yi2
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            ZE1 ze1 = ZE1.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C6718oz0.e(list).toArray(new String[0]));
        }
    }
}
