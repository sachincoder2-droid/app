package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: renamed from: q50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7016q50 implements InterfaceC9007xX {
    public final /* synthetic */ C6825pN0 O;
    public final /* synthetic */ EmojiCompatInitializer P;

    public C7016q50(EmojiCompatInitializer emojiCompatInitializer, C6825pN0 c6825pN0) {
        this.P = emojiCompatInitializer;
        this.O = c6825pN0;
    }

    @Override // defpackage.InterfaceC9007xX
    public final void onResume(InterfaceC6289nN0 interfaceC6289nN0) {
        this.P.getClass();
        (Build.VERSION.SDK_INT >= 28 ? HQ.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC7819t50(0), 500L);
        this.O.f(this);
    }
}
