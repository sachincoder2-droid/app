package defpackage;

import android.content.Context;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public final class S40 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ Context P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S40(Context context, T40 t40) {
        super(0);
        this.P = context;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Context context = this.P;
        try {
            try {
                return EncryptedSharedPreferences.create(context, "maya_email", new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            } catch (Throwable unused) {
                return context.getSharedPreferences("maya_email_fallback", 0);
            }
        } catch (Exception unused2) {
            context.deleteSharedPreferences("maya_email");
            return context.getSharedPreferences("maya_email_fallback", 0);
        }
    }
}
