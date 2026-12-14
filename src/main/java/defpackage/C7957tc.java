package defpackage;

import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7957tc implements XX, InterfaceC2036To2 {
    public final String O;

    public /* synthetic */ C7957tc(String str) {
        this.O = str;
    }

    @Override // defpackage.XX
    public boolean a(SSLSocket sSLSocket) {
        return AbstractC8011tn2.u(sSLSocket.getClass().getName(), this.O + '.', false);
    }

    @Override // defpackage.XX
    public InterfaceC9330yi2 b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new C8225uc(superclass);
    }

    @Override // defpackage.InterfaceC2036To2
    public String c() {
        return this.O;
    }

    @Override // defpackage.InterfaceC2036To2
    public void d(InterfaceC1932So2 interfaceC1932So2) {
    }

    public C7957tc() {
        this.O = "com.google.android.gms.org.conscrypt";
    }
}
