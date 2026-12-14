package defpackage;

import android.content.Context;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public final class Z1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ C5124j2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z1(C5124j2 c5124j2) {
        super(0);
        this.P = c5124j2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        C5124j2 c5124j2 = this.P;
        Context context = c5124j2.a;
        Context context2 = c5124j2.a;
        try {
            try {
                return EncryptedSharedPreferences.create(context2, "maya_sync_secure", new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            } catch (Throwable unused) {
                return context2.getSharedPreferences("maya_sync_secure_fallback", 0);
            }
        } catch (Exception unused2) {
            context2.deleteSharedPreferences("maya_sync_secure");
            return context2.getSharedPreferences("maya_sync_secure_fallback", 0);
        }
    }
}
