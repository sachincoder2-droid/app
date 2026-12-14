package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* JADX INFO: renamed from: yl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9343yl2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5766lQ1 S;
    public int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C3447ck2 W;
    public final /* synthetic */ int X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9343yl2(C3447ck2 c3447ck2, int i, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c3447ck2;
        this.X = i;
        this.Y = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9343yl2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9343yl2 c9343yl2 = new C9343yl2(this.W, this.X, this.Y, interfaceC4174fU);
        c9343yl2.V = obj;
        return c9343yl2;
    }

    /* JADX WARN: Code duplicated, block: B:139:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0128 A[Catch: all -> 0x012b, TRY_LEAVE, TryCatch #3 {all -> 0x012b, blocks: (B:56:0x0122, B:58:0x0128), top: B:110:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0131 A[Catch: all -> 0x0134, TRY_LEAVE, TryCatch #9 {all -> 0x0134, blocks: (B:59:0x012b, B:61:0x0131), top: B:120:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:64:0x013a A[Catch: all -> 0x0176, PHI: r0 r14
  0x013a: PHI (r0v21 ??) = (r0v26 ??), (r0v27 ??) binds: [B:84:0x0173, B:63:0x0138] A[DONT_GENERATE, DONT_INLINE]
  0x013a: PHI (r14v15 android.media.AudioTrack) = (r14v10 android.media.AudioTrack), (r14v17 android.media.AudioTrack) binds: [B:84:0x0173, B:63:0x0138] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #12 {all -> 0x0176, blocks: (B:62:0x0134, B:64:0x013a, B:83:0x016f), top: B:126:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0147 A[Catch: all -> 0x014a, TRY_LEAVE, TryCatch #2 {all -> 0x014a, blocks: (B:67:0x0141, B:69:0x0147), top: B:108:0x0141 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0150 A[Catch: all -> 0x0153, TRY_LEAVE, TryCatch #7 {all -> 0x0153, blocks: (B:70:0x014a, B:72:0x0150), top: B:118:0x014a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0159 A[Catch: all -> 0x015c, TRY_LEAVE, TryCatch #16 {all -> 0x015c, blocks: (B:73:0x0153, B:75:0x0159), top: B:131:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0163 A[Catch: all -> 0x0166, TRY_LEAVE, TryCatch #1 {all -> 0x0166, blocks: (B:77:0x015d, B:79:0x0163), top: B:106:0x015d }] */
    /* JADX WARN: Code duplicated, block: B:82:0x016c A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #5 {all -> 0x016f, blocks: (B:80:0x0166, B:82:0x016c), top: B:114:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0178  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ck2] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C5766lQ1 c5766lQ1;
        AudioTrack audioTrack;
        AudioTrack audioTrack2;
        AudioTrack audioTrack3;
        AudioTrack audioTrack4;
        AudioTrack audioTrack5;
        AudioTrack audioTrack6;
        AudioTrack audioTrack7;
        AudioTrack audioTrack8;
        ?? r0 = this.W;
        XU xu = XU.O;
        int i = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.V;
                C5766lQ1 c5766lQ2 = new C5766lQ1();
                try {
                    try {
                        int i2 = r0.b;
                        int i3 = r0.b;
                        byte[] bArr = r0.a;
                        int minBufferSize = AudioTrack.getMinBufferSize(i2, 4, 2);
                        int i4 = i3 / 2;
                        if (minBufferSize < i4) {
                            minBufferSize = i4;
                        }
                        AudioTrack.Builder audioFormat = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(this.X).setContentType(1).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i3).setChannelMask(4).build());
                        int length = bArr.length;
                        int i5 = minBufferSize * 4;
                        if (length > i5) {
                            length = i5;
                        }
                        AudioTrack audioTrackBuild = audioFormat.setBufferSizeInBytes(Math.max(minBufferSize, length)).setTransferMode(1).build();
                        c5766lQ2.O = audioTrackBuild;
                        audioTrackBuild.play();
                        int i6 = 0;
                        while (i6 < bArr.length && AbstractC7981tg3.l(this.P)) {
                            try {
                                InterfaceC0035Ai0 interfaceC0035Ai0 = this.Y;
                                if (interfaceC0035Ai0 != null && ((Boolean) interfaceC0035Ai0.a()).booleanValue()) {
                                    AbstractC3806e6.c("TTS playback cut - a live session took the speaker");
                                    try {
                                        audioTrackBuild.pause();
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        audioTrackBuild.flush();
                                    } catch (Throwable unused2) {
                                    }
                                    Boolean bool = Boolean.TRUE;
                                    try {
                                        AudioTrack audioTrack9 = (AudioTrack) c5766lQ2.O;
                                        if (audioTrack9 != null) {
                                            audioTrack9.pause();
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                    try {
                                        AudioTrack audioTrack10 = (AudioTrack) c5766lQ2.O;
                                        if (audioTrack10 != null) {
                                            audioTrack10.flush();
                                        }
                                    } catch (Throwable unused4) {
                                    }
                                    try {
                                        AudioTrack audioTrack11 = (AudioTrack) c5766lQ2.O;
                                        if (audioTrack11 != null) {
                                            audioTrack11.release();
                                        }
                                    } catch (Throwable unused5) {
                                    }
                                    return bool;
                                }
                                int iWrite = audioTrackBuild.write(bArr, i6, Math.min(4096, bArr.length - i6));
                                if (iWrite <= 0) {
                                    break;
                                }
                                i6 += iWrite;
                            } catch (Exception unused6) {
                                c5766lQ1 = c5766lQ2;
                                r0 = 1;
                                audioTrack6 = (AudioTrack) c5766lQ1.O;
                                if (audioTrack6 != null) {
                                    audioTrack6.pause();
                                }
                                audioTrack5 = (AudioTrack) c5766lQ1.O;
                                if (audioTrack5 != null) {
                                    audioTrack5.flush();
                                }
                                audioTrack4 = (AudioTrack) c5766lQ1.O;
                                r0 = r0;
                                if (audioTrack4 != null) {
                                }
                                return Boolean.valueOf(r0 != 0);
                            }
                        }
                        long jC = (AbstractC9316yf3.c((((long) bArr.length) / 2) - ((long) audioTrackBuild.getPlaybackHeadPosition()), 0L) * 1000) / ((long) i3);
                        audioTrackBuild.stop();
                        long jMin = Math.min(jC + 120, 30000L);
                        this.V = wu;
                        this.S = c5766lQ2;
                        this.T = 1;
                        this.U = 1;
                        if (R03.b(jMin, this) == xu) {
                            return xu;
                        }
                        c5766lQ1 = c5766lQ2;
                        r0 = 1;
                        audioTrack8 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack8 != null) {
                            audioTrack8.pause();
                        }
                        audioTrack7 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack7 != null) {
                            audioTrack7.flush();
                        }
                        audioTrack4 = (AudioTrack) c5766lQ1.O;
                        r0 = r0;
                        if (audioTrack4 != null) {
                            audioTrack4.release();
                        }
                    } catch (Throwable th) {
                        th = th;
                        c5766lQ1 = c5766lQ2;
                        audioTrack3 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack3 != null) {
                            audioTrack3.pause();
                        }
                        audioTrack2 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack2 != null) {
                            audioTrack2.flush();
                        }
                        audioTrack = (AudioTrack) c5766lQ1.O;
                        if (audioTrack != null) {
                            throw th;
                        }
                        audioTrack.release();
                        throw th;
                    }
                } catch (Exception unused7) {
                    c5766lQ1 = c5766lQ2;
                    r0 = 0;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0 = this.T;
                c5766lQ1 = this.S;
                try {
                    Gg3.i(obj);
                    r0 = r0;
                    try {
                        audioTrack8 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack8 != null) {
                            audioTrack8.pause();
                        }
                    } catch (Throwable unused8) {
                    }
                    try {
                        audioTrack7 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack7 != null) {
                            audioTrack7.flush();
                        }
                    } catch (Throwable unused9) {
                    }
                    audioTrack4 = (AudioTrack) c5766lQ1.O;
                    r0 = r0;
                    if (audioTrack4 != null) {
                        audioTrack4.release();
                    }
                } catch (Exception unused10) {
                    try {
                        audioTrack6 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack6 != null) {
                            audioTrack6.pause();
                        }
                    } catch (Throwable unused11) {
                    }
                    try {
                        audioTrack5 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack5 != null) {
                            audioTrack5.flush();
                        }
                    } catch (Throwable unused12) {
                    }
                    audioTrack4 = (AudioTrack) c5766lQ1.O;
                    r0 = r0;
                    if (audioTrack4 != null) {
                    }
                    return Boolean.valueOf(r0 != 0);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        audioTrack3 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack3 != null) {
                            audioTrack3.pause();
                        }
                    } catch (Throwable unused13) {
                    }
                    try {
                        audioTrack2 = (AudioTrack) c5766lQ1.O;
                        if (audioTrack2 != null) {
                            audioTrack2.flush();
                        }
                    } catch (Throwable unused14) {
                    }
                    try {
                        audioTrack = (AudioTrack) c5766lQ1.O;
                        if (audioTrack != null) {
                            throw th;
                        }
                        audioTrack.release();
                        throw th;
                    } catch (Throwable unused15) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused16) {
        }
        return Boolean.valueOf(r0 != 0);
    }
}
