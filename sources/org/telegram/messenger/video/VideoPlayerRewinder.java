package org.telegram.messenger.video;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.PhotoViewerWebView;
import org.telegram.ui.Components.SeekSpeedDrawable;
import org.telegram.ui.Components.VideoPlayer;

/* JADX INFO: loaded from: classes4.dex */
public class VideoPlayerRewinder {
    private boolean fastSeeking;
    private VideoFramesRewinder framesRewinder;
    private long rewindBackSeekLastPlayerPosition;
    public boolean rewindByBackSeek;
    public int rewindCount;
    private boolean rewindForward;
    private long rewindLastTime;
    private long rewindLastUpdatePlayerTime;
    public boolean rewinding;
    private SeekSpeedDrawable seekSpeedDrawable;
    private long startRewindFrom;
    private Runnable updateRewindRunnable;
    private float value;
    private VideoPlayer videoPlayer;
    private boolean wasMuted;
    private boolean wasPaused;
    private PhotoViewerWebView webView;
    private float x;
    private long rewindBackSeekPlayerPosition = -1;
    private float playSpeed = 1.0f;
    private final Runnable backSeek = new Runnable() { // from class: org.telegram.messenger.video.VideoPlayerRewinder.1
        @Override // java.lang.Runnable
        public void run() {
            VideoPlayerRewinder videoPlayerRewinder = VideoPlayerRewinder.this;
            if (videoPlayerRewinder.videoPlayer == null) {
                videoPlayerRewinder.getClass();
                return;
            }
            long duration = videoPlayerRewinder.getDuration();
            if (duration == 0 || duration == -9223372036854775807L) {
                VideoPlayerRewinder.this.rewindLastTime = System.currentTimeMillis();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            VideoPlayerRewinder videoPlayerRewinder2 = VideoPlayerRewinder.this;
            long j = jCurrentTimeMillis - videoPlayerRewinder2.rewindLastTime;
            videoPlayerRewinder2.rewindLastTime = jCurrentTimeMillis;
            float fMax = Math.max(0.0f, (-videoPlayerRewinder2.getRewindSpeed()) * VideoPlayerRewinder.this.playSpeed);
            VideoPlayerRewinder videoPlayerRewinder3 = VideoPlayerRewinder.this;
            long j2 = videoPlayerRewinder3.rewindBackSeekPlayerPosition - ((long) (j * fMax));
            videoPlayerRewinder3.rewindBackSeekPlayerPosition = j2;
            videoPlayerRewinder3.rewindBackSeekPlayerPosition = Utilities.clamp(j2, duration, 0L);
            VideoPlayerRewinder videoPlayerRewinder4 = VideoPlayerRewinder.this;
            if (videoPlayerRewinder4.rewindByBackSeek) {
                long currentPosition = videoPlayerRewinder4.getCurrentPosition();
                VideoPlayerRewinder videoPlayerRewinder5 = VideoPlayerRewinder.this;
                long j3 = videoPlayerRewinder5.rewindBackSeekPlayerPosition;
                if (currentPosition > j3) {
                    long j4 = videoPlayerRewinder5.rewindLastTime;
                    if (j4 - videoPlayerRewinder5.rewindLastUpdatePlayerTime > 10) {
                        videoPlayerRewinder5.rewindLastUpdatePlayerTime = j4;
                        VideoFramesRewinder videoFramesRewinder = videoPlayerRewinder5.framesRewinder;
                        if (videoFramesRewinder != null) {
                            videoFramesRewinder.seek(j3, Math.abs(fMax));
                        } else {
                            videoPlayerRewinder5.seekTo(j3, false);
                        }
                    }
                }
            }
            VideoPlayerRewinder videoPlayerRewinder6 = VideoPlayerRewinder.this;
            long j5 = videoPlayerRewinder6.rewindBackSeekPlayerPosition;
            long j6 = j5 - videoPlayerRewinder6.startRewindFrom;
            float duration2 = j5 / videoPlayerRewinder6.getDuration();
            VideoPlayerRewinder videoPlayerRewinder7 = VideoPlayerRewinder.this;
            videoPlayerRewinder7.updateRewindProgressUi(j6, duration2, videoPlayerRewinder7.rewindByBackSeek);
            VideoPlayerRewinder videoPlayerRewinder8 = VideoPlayerRewinder.this;
            long j7 = videoPlayerRewinder8.rewindBackSeekPlayerPosition;
            if (j7 == 0 || j7 >= duration) {
                if (videoPlayerRewinder8.rewindByBackSeek) {
                    videoPlayerRewinder8.rewindLastUpdatePlayerTime = videoPlayerRewinder8.rewindLastTime;
                    videoPlayerRewinder8.seekTo(j7, false);
                }
                VideoPlayerRewinder.this.cancelRewind();
            }
            VideoPlayerRewinder videoPlayerRewinder9 = VideoPlayerRewinder.this;
            if (!videoPlayerRewinder9.rewinding || videoPlayerRewinder9.getRewindSpeed() >= 0.0f) {
                return;
            }
            AndroidUtilities.runOnUIThread(VideoPlayerRewinder.this.backSeek, 16L);
        }
    };

    public float getValueBySpeed(float f) {
        return f < -1.5f ? f + 1.9f : f;
    }

    protected void onRewindCanceled() {
    }

    protected void onRewindStart(boolean z) {
    }

    protected void updateRewindProgressUi(long j, float f, boolean z) {
    }

    public VideoPlayerRewinder(VideoFramesRewinder videoFramesRewinder) {
        this.framesRewinder = videoFramesRewinder;
    }

    public void startRewind(PhotoViewerWebView photoViewerWebView, boolean z, float f, float f2, SeekSpeedDrawable seekSpeedDrawable) {
        cancelRewind();
        this.videoPlayer = null;
        VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
        if (videoFramesRewinder != null) {
            videoFramesRewinder.release();
        }
        this.rewindByBackSeek = z;
        this.rewinding = true;
        this.rewindBackSeekPlayerPosition = -1L;
        this.seekSpeedDrawable = seekSpeedDrawable;
        this.playSpeed = f2;
        this.wasMuted = false;
        this.wasPaused = false;
        this.fastSeeking = false;
        this.rewindLastUpdatePlayerTime = 0L;
        this.x = f;
        this.value = getValueBySpeed(z ? 2.0f : -2.0f);
        this.rewindBackSeekLastPlayerPosition = -100L;
        if (seekSpeedDrawable != null) {
            seekSpeedDrawable.setSpeed(getRewindSpeed(), false);
            seekSpeedDrawable.setShown(true, true);
        }
    }

    public void startRewind(VideoPlayer videoPlayer, boolean z, float f, float f2, SeekSpeedDrawable seekSpeedDrawable) {
        cancelRewind();
        this.videoPlayer = null;
        VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
        if (videoFramesRewinder != null) {
            videoFramesRewinder.release();
        }
        this.rewindByBackSeek = z;
        this.rewinding = true;
        this.rewindBackSeekPlayerPosition = -1L;
        this.videoPlayer = videoPlayer;
        this.seekSpeedDrawable = seekSpeedDrawable;
        this.playSpeed = f2;
        this.wasMuted = videoPlayer != null && videoPlayer.isMuted();
        this.wasPaused = (videoPlayer == null || videoPlayer.isPlaying()) ? false : true;
        this.fastSeeking = false;
        this.rewindLastUpdatePlayerTime = 0L;
        this.x = f;
        this.value = getValueBySpeed(z ? 2.0f : -2.0f);
        this.rewindBackSeekLastPlayerPosition = -100L;
        if (seekSpeedDrawable != null) {
            seekSpeedDrawable.setSpeed(getRewindSpeed(), false);
            seekSpeedDrawable.setShown(true, true);
        }
        updateRewindSpeed();
    }

    public float getRewindSpeed() {
        float f = this.value;
        if (f < 0.4f) {
            f -= 1.9f;
        }
        return Utilities.clamp(f, 10.0f, -6.0f);
    }

    public void updateRewindSpeed() {
        VideoPlayer videoPlayer;
        float rewindSpeed = getRewindSpeed();
        boolean z = true;
        if (rewindSpeed < 0.0f) {
            if (this.rewindByBackSeek) {
                return;
            }
            this.rewindByBackSeek = true;
            this.rewindBackSeekPlayerPosition = getCurrentPosition();
            this.rewindLastTime = System.currentTimeMillis();
            AndroidUtilities.runOnUIThread(this.backSeek);
            setMuted(true);
            setPaused(true);
            setPlaybackSpeed(this.playSpeed);
            VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
            if (videoFramesRewinder == null || videoFramesRewinder.isReady() || (videoPlayer = this.videoPlayer) == null) {
                return;
            }
            this.framesRewinder.setup(videoPlayer.getLowestFile());
            return;
        }
        if (this.rewindByBackSeek) {
            this.rewindByBackSeek = false;
            AndroidUtilities.cancelRunOnUIThread(this.backSeek);
            if (!this.wasMuted && !this.wasPaused) {
                z = false;
            }
            setMuted(z);
            setPaused(false);
            VideoPlayer videoPlayer2 = this.videoPlayer;
            if (videoPlayer2 != null && this.framesRewinder != null) {
                long j = this.rewindBackSeekPlayerPosition;
                if (j >= 0) {
                    videoPlayer2.seekTo(j, false, new Runnable() { // from class: org.telegram.messenger.video.VideoPlayerRewinder$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$updateRewindSpeed$0();
                        }
                    });
                }
            }
        }
        setPlaybackSpeed(this.playSpeed * rewindSpeed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRewindSpeed$0() {
        VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
        if (videoFramesRewinder != null) {
            videoFramesRewinder.clearCurrent();
        }
    }

    public void setX(float f) {
        this.value -= (this.x - f) / AndroidUtilities.dp(40.0f);
        this.x = f;
        SeekSpeedDrawable seekSpeedDrawable = this.seekSpeedDrawable;
        if (seekSpeedDrawable != null) {
            seekSpeedDrawable.setSpeed(getRewindSpeed(), true);
        }
        updateRewindSpeed();
    }

    public void cancelRewind() {
        boolean z;
        if (this.rewinding) {
            this.rewinding = false;
            this.fastSeeking = false;
            VideoPlayer videoPlayer = this.videoPlayer;
            if (videoPlayer == null) {
                z = false;
            } else {
                if (this.rewindByBackSeek) {
                    if (this.framesRewinder != null) {
                        videoPlayer.seekTo(this.rewindBackSeekPlayerPosition, false, new Runnable() { // from class: org.telegram.messenger.video.VideoPlayerRewinder$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.lambda$cancelRewind$1();
                            }
                        });
                        z = true;
                        setPlaybackSpeed(this.playSpeed);
                    } else {
                        seekTo(this.rewindBackSeekPlayerPosition, false);
                    }
                } else {
                    seekTo(getCurrentPosition(), false);
                }
                z = false;
                setPlaybackSpeed(this.playSpeed);
            }
            setMuted(this.wasMuted);
            setPaused(this.wasPaused);
            AndroidUtilities.cancelRunOnUIThread(this.backSeek);
            VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
            if (videoFramesRewinder != null && !z) {
                videoFramesRewinder.release();
            }
            Runnable runnable = this.updateRewindRunnable;
            if (runnable != null) {
                AndroidUtilities.cancelRunOnUIThread(runnable);
                this.updateRewindRunnable = null;
            }
            onRewindCanceled();
            SeekSpeedDrawable seekSpeedDrawable = this.seekSpeedDrawable;
            if (seekSpeedDrawable != null) {
                seekSpeedDrawable.setShown(false, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelRewind$1() {
        VideoFramesRewinder videoFramesRewinder = this.framesRewinder;
        if (videoFramesRewinder != null) {
            videoFramesRewinder.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekTo(long j, boolean z) {
        VideoPlayer videoPlayer = this.videoPlayer;
        if (videoPlayer != null) {
            videoPlayer.seekTo(j, z);
        }
        this.rewindBackSeekLastPlayerPosition = j;
    }

    private void setMuted(boolean z) {
        VideoPlayer videoPlayer = this.videoPlayer;
        if (videoPlayer != null) {
            videoPlayer.setMute(z);
        }
    }

    private void setPaused(boolean z) {
        VideoPlayer videoPlayer = this.videoPlayer;
        if (videoPlayer != null) {
            if (z) {
                videoPlayer.pause();
            } else {
                videoPlayer.play();
            }
        }
    }

    private void setPlaybackSpeed(float f) {
        VideoPlayer videoPlayer = this.videoPlayer;
        if (videoPlayer == null) {
            return;
        }
        videoPlayer.setPlaybackSpeed(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getCurrentPosition() {
        VideoPlayer videoPlayer = this.videoPlayer;
        if (videoPlayer == null) {
            return 0L;
        }
        return videoPlayer.getCurrentPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getDuration() {
        VideoPlayer videoPlayer = this.videoPlayer;
        if (videoPlayer == null) {
            return 0L;
        }
        return videoPlayer.getDuration();
    }

    private boolean isPlaying() {
        VideoPlayer videoPlayer = this.videoPlayer;
        if (videoPlayer == null) {
            return false;
        }
        return videoPlayer.isPlaying();
    }

    public float getVideoProgress() {
        return this.rewindBackSeekPlayerPosition / getDuration();
    }
}
