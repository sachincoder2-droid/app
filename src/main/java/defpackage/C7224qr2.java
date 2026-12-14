package defpackage;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;

/* JADX INFO: renamed from: qr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7224qr2 {
    public final ComponentName a;
    public final C7781sx0 b;

    static {
        Ki3.U("SystemJobInfoConverter");
    }

    public C7224qr2(Context context, C7781sx0 c7781sx0) {
        this.b = c7781sx0;
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }
}
