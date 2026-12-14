package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Locale;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: renamed from: pq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6949pq extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8824wq S;
    public final /* synthetic */ C9403z01 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6949pq(C8824wq c8824wq, C9403z01 c9403z01, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8824wq;
        this.T = c9403z01;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6949pq) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6949pq(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        B01 b01 = B01.a;
        String str = ((C2141Up) this.S.b).a;
        String upperCase = AbstractC5868ln2.s0(this.T.a).toString().toUpperCase(Locale.ROOT);
        if (str.length() == 0 || !B01.n.e(upperCase)) {
            return null;
        }
        try {
            byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(new PBEKeySpec(str.toCharArray(), "MAYA-BLE:".concat(upperCase).getBytes(SD.b), 20000, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE)).getEncoded();
            if (encoded == null || encoded.length != 32) {
                return null;
            }
            return encoded;
        } catch (Exception unused) {
            return null;
        }
    }
}
