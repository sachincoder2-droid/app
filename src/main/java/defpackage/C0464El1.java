package defpackage;

import com.getmaya.android.agentic.ondevice.PcmSink;
import com.getmaya.android.agentic.ondevice.PocketTtsNative;
import java.util.Set;

/* JADX INFO: renamed from: El1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0464El1 {
    public final long a;
    public final String b;
    public final Set c;
    public volatile boolean d;
    public volatile boolean e;

    public C0464El1(long j, String str, Set set) {
        this.a = j;
        this.b = str;
        this.c = set;
    }

    public final boolean a(String str) {
        return !this.d && PocketTtsNative.nativeSetVoice(this.a, str) == 0 && PocketTtsNative.nativePrime(this.a) == 0;
    }

    public final InterfaceC0041Aj2 b(String str, String str2, final InterfaceC0555Fi0 interfaceC0555Fi0) {
        if (this.d) {
            return new C9067xj2("closed");
        }
        if (PocketTtsNative.nativeSetVoice(this.a, str) != 0) {
            return new C9067xj2(AbstractC6079mb1.e("no voice '", str, "'"));
        }
        final Double dN = AbstractC7404rY0.n();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final C5498kQ1 c5498kQ1 = new C5498kQ1();
        this.e = false;
        int iNativeSpeak = PocketTtsNative.nativeSpeak(this.a, str2.getBytes(SD.a), new PcmSink() { // from class: Dl1
            /* JADX WARN: Code duplicated, block: B:18:0x005f A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
            @Override // com.getmaya.android.agentic.ondevice.PcmSink
            public final boolean onPcm(byte[] bArr, int i) {
                InterfaceC0555Fi0 interfaceC0555Fi1 = interfaceC0555Fi0;
                Double d = dN;
                C5498kQ1 c5498kQ2 = c5498kQ1;
                C0464El1 c0464El1 = this;
                long j = jCurrentTimeMillis;
                try {
                    boolean zBooleanValue = ((Boolean) interfaceC0555Fi1.j(bArr, Integer.valueOf(i))).booleanValue();
                    if (d != null && zBooleanValue) {
                        long j2 = c5498kQ2.O + ((long) i);
                        c5498kQ2.O = j2;
                        long jMax = Math.max(0L, Math.round(d.doubleValue() * ((j2 * 1000) / 48000)) - (System.currentTimeMillis() - j));
                        while (jMax > 0 && !c0464El1.e) {
                            long jMin = Math.min(jMax, 20L);
                            try {
                                Thread.sleep(jMin);
                                jMax -= jMin;
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                if (c0464El1.e) {
                                    return false;
                                }
                                return true;
                            }
                        }
                        if (c0464El1.e) {
                            return true;
                        }
                        return false;
                    }
                    return zBooleanValue;
                } catch (Exception unused2) {
                    return false;
                }
            }
        });
        if (iNativeSpeak == -7) {
            return C9335yj2.a;
        }
        if (iNativeSpeak == 0) {
            return C8799wj2.a;
        }
        if (iNativeSpeak == 1) {
            return C9603zj2.a;
        }
        String strNativeLastError = PocketTtsNative.nativeLastError(this.a);
        if (strNativeLastError == null) {
            strNativeLastError = "";
        }
        return new C9067xj2(AbstractC6079mb1.c(iNativeSpeak, "code ", " ", AbstractC5868ln2.p0(120, strNativeLastError)));
    }
}
