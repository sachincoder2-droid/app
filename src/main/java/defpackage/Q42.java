package defpackage;

import android.net.Uri;
import com.getmaya.android.relay.SendToPcActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class Q42 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ SendToPcActivity S;
    public final /* synthetic */ C5434kA1 T;
    public final /* synthetic */ Uri U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q42(SendToPcActivity sendToPcActivity, C5434kA1 c5434kA1, Uri uri, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = sendToPcActivity;
        this.T = c5434kA1;
        this.U = uri;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Q42) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Q42(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C5434kA1 c5434kA1 = this.T;
        Uri uri = this.U;
        int i = SendToPcActivity.O;
        SendToPcActivity sendToPcActivity = this.S;
        sendToPcActivity.getClass();
        try {
            C0104Az1 c0104Az1K = c5434kA1.k(uri);
            if (c0104Az1K == null) {
                return null;
            }
            File file = new File(c5434kA1.f, AbstractC5868ln2.p0(12, AbstractC8011tn2.r(UUID.randomUUID().toString(), "-", "", false)));
            file.mkdirs();
            File file2 = new File(file, C6536oI.Y(c0104Az1K.b));
            InputStream inputStreamOpenInputStream = sendToPcActivity.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    AbstractC9048xf3.e(inputStreamOpenInputStream, fileOutputStream);
                    AbstractC8254uh3.a(fileOutputStream, null);
                    AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                    if (file2.length() <= 0) {
                        file2.delete();
                        file.delete();
                        return null;
                    }
                    nu1 = new C0104Az1(Uri.fromFile(file2).toString(), file2.length(), c0104Az1K.b, c0104Az1K.c);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC8254uh3.a(inputStreamOpenInputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            nu1 = new NU1(th5);
        }
        return (C0104Az1) (nu1 instanceof NU1 ? null : nu1);
    }
}
