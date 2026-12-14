package defpackage;

import android.os.Bundle;
import android.speech.RecognitionListener;

/* JADX INFO: renamed from: pv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6969pv implements RecognitionListener {
    public final /* synthetic */ C7504rv a;

    public C6969pv(C7504rv c7504rv) {
        this.a = c7504rv;
    }

    @Override // android.speech.RecognitionListener
    public final void onBeginningOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public final void onBufferReceived(byte[] bArr) {
    }

    @Override // android.speech.RecognitionListener
    public final void onEndOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public final void onError(int i) {
        C7504rv c7504rv = this.a;
        c7504rv.getClass();
        if (i != 9) {
            C7504rv.b(c7504rv);
        } else {
            c7504rv.b.post(new M7(8, c7504rv, EnumC4827hv.Q));
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onEvent(int i, Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public final void onPartialResults(Bundle bundle) {
        C7504rv.a(this.a, bundle);
    }

    @Override // android.speech.RecognitionListener
    public final void onReadyForSpeech(Bundle bundle) {
        this.a.j = true;
    }

    @Override // android.speech.RecognitionListener
    public final void onResults(Bundle bundle) {
        C7504rv c7504rv = this.a;
        if (C7504rv.a(c7504rv, bundle) == null) {
            C7504rv.b(c7504rv);
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onRmsChanged(float f) {
    }
}
