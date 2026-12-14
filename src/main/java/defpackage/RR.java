package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes2.dex */
public final class RR implements XX {
    @Override // defpackage.XX
    public final boolean a(SSLSocket sSLSocket) {
        boolean z = QR.d;
        return OR.b() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.XX
    public final InterfaceC9330yi2 b(SSLSocket sSLSocket) {
        return new SR();
    }
}
