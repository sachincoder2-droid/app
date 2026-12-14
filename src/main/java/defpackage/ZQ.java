package defpackage;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class ZQ {
    public final List a;
    public int b;
    public boolean c;
    public boolean d;

    public ZQ(List list) {
        this.a = list;
    }

    public final YQ a(SSLSocket sSLSocket) throws UnknownServiceException {
        YQ yq;
        int i;
        boolean z;
        int i2 = this.b;
        List list = this.a;
        int size = list.size();
        while (true) {
            if (i2 >= size) {
                yq = null;
                break;
            }
            yq = (YQ) list.get(i2);
            if (yq.b(sSLSocket)) {
                this.b = i2 + 1;
                break;
            }
            i2++;
        }
        if (yq == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.d + ", modes=" + list + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        int i3 = this.b;
        int size2 = list.size();
        while (true) {
            i = 0;
            if (i3 >= size2) {
                z = false;
                break;
            }
            if (((YQ) list.get(i3)).b(sSLSocket)) {
                z = true;
                break;
            }
            i3++;
        }
        this.c = z;
        boolean z2 = this.d;
        String[] strArr = yq.c;
        String[] strArrP = strArr != null ? AbstractC5471kJ2.p(sSLSocket.getEnabledCipherSuites(), strArr, C4926iH.c) : sSLSocket.getEnabledCipherSuites();
        String[] strArr2 = yq.d;
        String[] strArrP2 = strArr2 != null ? AbstractC5471kJ2.p(sSLSocket.getEnabledProtocols(), strArr2, C1088Kl1.b) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        C8751wa c8751wa = C4926iH.c;
        byte[] bArr = AbstractC5471kJ2.a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (c8751wa.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i++;
        }
        if (z2 && i != -1) {
            String str = supportedCipherSuites[i];
            strArrP = (String[]) Arrays.copyOf(strArrP, strArrP.length + 1);
            strArrP[strArrP.length - 1] = str;
        }
        XQ xq = new XQ();
        xq.a = yq.a;
        xq.c = strArr;
        xq.d = strArr2;
        xq.b = yq.b;
        xq.c((String[]) Arrays.copyOf(strArrP, strArrP.length));
        xq.f((String[]) Arrays.copyOf(strArrP2, strArrP2.length));
        YQ yqA = xq.a();
        if (yqA.c() != null) {
            sSLSocket.setEnabledProtocols(yqA.d);
        }
        if (yqA.a() != null) {
            sSLSocket.setEnabledCipherSuites(yqA.c);
        }
        return yq;
    }
}
