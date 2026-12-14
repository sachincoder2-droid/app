package defpackage;

import android.speech.tts.UtteranceProgressListener;

/* JADX INFO: loaded from: classes.dex */
public final class N70 extends UtteranceProgressListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ N70(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        switch (this.a) {
            case 0:
                P70 p70 = (P70) this.b;
                p70.b.post(new K70(p70, 1));
                break;
            default:
                ((C4682hN) ((InterfaceC4414gN) this.b)).j0(Boolean.TRUE);
                break;
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
        switch (this.a) {
            case 0:
                P70 p70 = (P70) this.b;
                p70.b.post(new K70(p70, 1));
                break;
            default:
                ((C4682hN) ((InterfaceC4414gN) this.b)).j0(Boolean.FALSE);
                break;
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
        int i = this.a;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str, int i) {
        switch (this.a) {
            case 0:
                P70 p70 = (P70) this.b;
                p70.b.post(new K70(p70, 1));
                break;
            default:
                ((C4682hN) ((InterfaceC4414gN) this.b)).j0(Boolean.FALSE);
                break;
        }
    }
}
