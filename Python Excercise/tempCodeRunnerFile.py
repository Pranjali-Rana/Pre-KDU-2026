rint("Top 3 most watched movies:")
for movie, count in sorted_movies[:3]:
    print(movie, ":", count)
