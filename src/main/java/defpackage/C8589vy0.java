package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: vy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8589vy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5646kz0 S;
    public final /* synthetic */ C9036xd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8589vy0(C5646kz0 c5646kz0, C9036xd1 c9036xd1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5646kz0;
        this.T = c9036xd1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8589vy0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8589vy0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9036xd1 c9036xd1 = this.T;
        C5646kz0 c5646kz0 = this.S;
        c5646kz0.getClass();
        try {
            InputStream inputStreamOpenInputStream = c5646kz0.a.getContentResolver().openInputStream(c9036xd1.b);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    int i = inputStreamOpenInputStream.read(bArr);
                    if (i < 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (!(!(byteArray.length == 0))) {
                            byteArray = null;
                        }
                        AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                        return byteArray;
                    }
                    j += (long) i;
                    if (j > 41943040) {
                        AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                        return null;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                    return null;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(inputStreamOpenInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
