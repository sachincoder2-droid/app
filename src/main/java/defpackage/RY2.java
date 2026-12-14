package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class RY2 extends HandlerC5267jZ2 {
    public final Context a;
    public final /* synthetic */ C0051Am0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RY2(C0051Am0 c0051Am0, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        this.b = c0051Am0;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = C0155Bm0.a;
        C0051Am0 c0051Am0 = this.b;
        Context context = this.a;
        int iC = c0051Am0.c(context, i);
        int i2 = AbstractC0571Fm0.c;
        if (iC == 1 || iC == 2 || iC == 3 || iC == 9) {
            Intent intentB = c0051Am0.b(iC, context, "n");
            c0051Am0.g(context, iC, intentB == null ? null : PendingIntent.getActivity(context, 0, intentB, 201326592));
        }
    }
}
