# StreamLux v2.7.4 Release Notes

## What's New
* **Download Whole Seasons**: You can now download an entire season of your favorite TV show with a single tap! The new "Download Season" button will automatically fetch the best quality links for every episode and queue them in your background downloads.
* **Offline Playback Fixed**: We completely overhauled the offline playback engine. Downloaded movies and TV episodes will now play flawlessly when your device has no internet connection, and you no longer need to manually grant aggressive storage permissions for the app to access its own downloads.

## Technical Details
* **Fixed**: Database lookup logic issue causing TV episodes to fail to link their unique download IDs.
* **Fixed**: Deadlock in `VideoPlayerScreen` requiring `READ_MEDIA_VIDEO` storage permissions to access safe `DownloadManager` `content://` URIs.
* **Added**: Recursive bulk download functionality to `MediaDetailViewModel`.
