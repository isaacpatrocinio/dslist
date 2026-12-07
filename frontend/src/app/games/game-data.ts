export interface GameMin {
  id: number;
  title: string;
  gameYear: number;
  shortDescription: string;
}

export interface GameDetails {
  id: number;
  title: string;
  gameYear: number;
  genre: string;
  shortDescription: string;
  longDescription: string;
  platforms: string;
  score: number;
  imgUrl: string;
}
