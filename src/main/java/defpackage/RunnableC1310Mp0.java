package defpackage;

import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioTrack;
import java.io.File;

/* JADX INFO: renamed from: Mp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1310Mp0 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1414Np0 P;

    public /* synthetic */ RunnableC1310Mp0(C1414Np0 c1414Np0, int i) {
        this.O = i;
        this.P = c1414Np0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object nu1;
        AudioTrack audioTrackB = null;
        switch (this.O) {
            case 0:
                C1414Np0 c1414Np0 = this.P;
                synchronized (c1414Np0) {
                    if (c1414Np0.f && c1414Np0.l) {
                        try {
                            Intent intentRegisterReceiver = c1414Np0.c.registerReceiver(null, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
                            nu1 = Integer.valueOf(intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1) : -1);
                            break;
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = -1;
                        }
                        if (((Number) nu1).intValue() == 1) {
                            AbstractC3806e6.c("RING route bluetooth sco connected");
                            return;
                        }
                        AbstractC3806e6.c("RING route bluetooth sco not connected in 4000ms: earpiece");
                        try {
                            c1414Np0.d.setBluetoothScoOn(false);
                            c1414Np0.d.stopBluetoothSco();
                            break;
                        } catch (Throwable unused) {
                        }
                        c1414Np0.l = false;
                        c1414Np0.m = true;
                        c1414Np0.i();
                        return;
                    }
                    return;
                }
            case 1:
                C1414Np0 c1414Np1 = this.P;
                int i = 0;
                while (c1414Np1.f) {
                    try {
                        try {
                            try {
                                if (c1414Np1.u) {
                                    c1414Np1.u = false;
                                    if (audioTrackB != null) {
                                        try {
                                            audioTrackB.pause();
                                            audioTrackB.flush();
                                            audioTrackB.play();
                                            break;
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                }
                                A10 a10A = c1414Np1.t.a();
                                if (a10A != null) {
                                    if (audioTrackB == null || a10A.b != i) {
                                        if (audioTrackB != null) {
                                            try {
                                                audioTrackB.stop();
                                                break;
                                            } catch (Throwable unused3) {
                                            }
                                            try {
                                                audioTrackB.release();
                                                break;
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        audioTrackB = C1414Np0.b(a10A.b);
                                        i = a10A.b;
                                        if (audioTrackB == null) {
                                            c1414Np1.c("track");
                                            return;
                                        }
                                        File file = AbstractC3806e6.a;
                                        AbstractC3806e6.c("RING first-in sr=" + i);
                                    }
                                    byte[] bArr = a10A.a;
                                    audioTrackB.write(bArr, 0, bArr.length);
                                }
                            } catch (InterruptedException unused5) {
                                if (audioTrackB == null) {
                                    return;
                                } else {
                                    audioTrackB.pause();
                                }
                            } catch (Exception e) {
                                c1414Np1.c("play_" + e.getClass().getSimpleName());
                                if (audioTrackB == null) {
                                    return;
                                } else {
                                    audioTrackB.pause();
                                }
                            }
                        } catch (Throwable unused6) {
                        }
                    } catch (Throwable th2) {
                        if (audioTrackB != null) {
                            try {
                                audioTrackB.pause();
                                audioTrackB.flush();
                                break;
                            } catch (Throwable unused7) {
                            }
                            try {
                                audioTrackB.release();
                                break;
                            } catch (Throwable unused8) {
                            }
                        }
                        throw th2;
                    }
                }
                if (audioTrackB != null) {
                    audioTrackB.pause();
                    audioTrackB.flush();
                    try {
                        audioTrackB.release();
                        return;
                    } catch (Throwable unused9) {
                        return;
                    }
                }
                return;
            case 2:
                this.P.i();
                return;
            default:
                this.P.i();
                return;
        }
    }
}
