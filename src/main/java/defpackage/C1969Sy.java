package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: Sy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1969Sy extends AbstractC3424cf3 {
    public final /* synthetic */ InterfaceC2077Tz a;

    public C1969Sy(C2181Uz c2181Uz) {
        this.a = c2181Uz;
    }

    @Override // defpackage.AbstractC3424cf3
    public final void g(InterfaceC1446Nx0 interfaceC1446Nx0) throws Exception {
        ByteBuffer byteBufferA = interfaceC1446Nx0.k()[0].A();
        byte[] bArr = new byte[byteBufferA.remaining()];
        byteBufferA.get(bArr);
        interfaceC1446Nx0.close();
        this.a.l(bArr);
    }

    @Override // defpackage.AbstractC3424cf3
    public final void h(C0195Bw0 c0195Bw0) {
        this.a.l(null);
    }
}
