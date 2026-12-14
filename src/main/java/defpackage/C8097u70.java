package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: u70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8097u70 {
    public static volatile C8097u70 c;
    public static volatile C8097u70 e;
    public final SharedPreferences a;
    public static final H53 b = new H53(26);
    public static final UF0 d = new UF0(5);

    public C8097u70(Context context, int i) {
        boolean zIsEmpty;
        switch (i) {
            case 1:
                this.a = context.getSharedPreferences("maya_ops", 0);
                return;
            case 2:
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
                this.a = sharedPreferences;
                File file = new File(IT.c(context), "com.google.android.gms.appid-no-backup");
                if (file.exists()) {
                    return;
                }
                try {
                    if (file.createNewFile()) {
                        synchronized (this) {
                            zIsEmpty = sharedPreferences.getAll().isEmpty();
                        }
                        if (zIsEmpty) {
                            return;
                        }
                        synchronized (this) {
                            sharedPreferences.edit().clear().commit();
                        }
                        return;
                    }
                    return;
                } catch (IOException e2) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        e2.getMessage();
                        return;
                    }
                    return;
                }
            default:
                this.a = context.getSharedPreferences("maya_episodic", 0);
                return;
        }
    }

    public boolean a() {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences.getBoolean("user_enabled", true) && sharedPreferences.getBoolean("server_enabled", true);
    }
}
