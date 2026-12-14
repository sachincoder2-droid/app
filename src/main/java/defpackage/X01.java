package defpackage;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: classes.dex */
public final class X01 implements ValueCallback {
    public final /* synthetic */ InterfaceC2077Tz a;

    public X01(C2181Uz c2181Uz) {
        this.a = c2181Uz;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        InterfaceC2077Tz interfaceC2077Tz = this.a;
        if (interfaceC2077Tz.c()) {
            interfaceC2077Tz.l(str);
        }
    }
}
